package okhttp3.internal.cache2;

import defpackage.y55;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Relay$RelaySource implements Source {
    private FileOperator fileOperator;
    private long sourcePos;
    final /* synthetic */ Relay this$0;
    private final Timeout timeout = new Timeout();

    public Relay$RelaySource(Relay relay) {
        this.this$0 = relay;
        RandomAccessFile file = relay.getFile();
        file.getClass();
        FileChannel channel = file.getChannel();
        channel.getClass();
        this.fileOperator = new FileOperator(channel);
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.fileOperator == null) {
            return;
        }
        RandomAccessFile randomAccessFile = null;
        this.fileOperator = null;
        Relay relay = this.this$0;
        synchronized (relay) {
            try {
                relay.setSourceCount(relay.getSourceCount() - 1);
                if (relay.getSourceCount() == 0) {
                    RandomAccessFile file = relay.getFile();
                    relay.setFile(null);
                    randomAccessFile = file;
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (randomAccessFile != null) {
            Util.closeQuietly(randomAccessFile);
        }
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        char c;
        buffer.getClass();
        if (this.fileOperator == null) {
            uk5.a("Check failed.");
            return 0L;
        }
        Relay relay = this.this$0;
        synchronized (relay) {
            while (true) {
                try {
                    if (this.sourcePos != relay.getUpstreamPos()) {
                        long upstreamPos = relay.getUpstreamPos() - relay.getBuffer().size();
                        if (this.sourcePos < upstreamPos) {
                            c = 2;
                            break;
                        }
                        long jMin = Math.min(j, relay.getUpstreamPos() - this.sourcePos);
                        relay.getBuffer().copyTo(buffer, this.sourcePos - upstreamPos, jMin);
                        this.sourcePos += jMin;
                        return jMin;
                    }
                    if (!relay.getComplete()) {
                        if (relay.getUpstreamReader() == null) {
                            relay.setUpstreamReader(Thread.currentThread());
                            c = 1;
                            break;
                        }
                        this.timeout.waitUntilNotified(relay);
                    } else {
                        return -1L;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Relay relay2 = this.this$0;
            if (c == 2) {
                long jMin2 = Math.min(j, relay2.getUpstreamPos() - this.sourcePos);
                FileOperator fileOperator = this.fileOperator;
                fileOperator.getClass();
                fileOperator.read(this.sourcePos + 32, buffer, jMin2);
                this.sourcePos += jMin2;
                return jMin2;
            }
            try {
                Source upstream = relay2.getUpstream();
                upstream.getClass();
                long j2 = upstream.read(this.this$0.getUpstreamBuffer(), this.this$0.getBufferMaxSize());
                if (j2 == -1) {
                    Relay relay3 = this.this$0;
                    relay3.commit(relay3.getUpstreamPos());
                    Relay relay4 = this.this$0;
                    synchronized (relay4) {
                        relay4.setUpstreamReader(null);
                        relay4.notifyAll();
                        y55 y55Var = y55.a;
                    }
                    return -1L;
                }
                long jMin3 = Math.min(j2, j);
                this.this$0.getUpstreamBuffer().copyTo(buffer, 0L, jMin3);
                this.sourcePos += jMin3;
                FileOperator fileOperator2 = this.fileOperator;
                fileOperator2.getClass();
                fileOperator2.write(this.this$0.getUpstreamPos() + 32, this.this$0.getUpstreamBuffer().m252clone(), j2);
                Relay relay5 = this.this$0;
                synchronized (relay5) {
                    try {
                        relay5.getBuffer().write(relay5.getUpstreamBuffer(), j2);
                        if (relay5.getBuffer().size() > relay5.getBufferMaxSize()) {
                            relay5.getBuffer().skip(relay5.getBuffer().size() - relay5.getBufferMaxSize());
                        }
                        relay5.setUpstreamPos(relay5.getUpstreamPos() + j2);
                        y55 y55Var2 = y55.a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                Relay relay6 = this.this$0;
                synchronized (relay6) {
                    relay6.setUpstreamReader(null);
                    relay6.notifyAll();
                }
                return jMin3;
            } catch (Throwable th3) {
                Relay relay7 = this.this$0;
                synchronized (relay7) {
                    relay7.setUpstreamReader(null);
                    relay7.notifyAll();
                    y55 y55Var3 = y55.a;
                    throw th3;
                }
            }
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }
}
