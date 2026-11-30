package okhttp3.internal.http2;

import io.netty.handler.codec.dns.DnsRecord;
import io.netty.handler.codec.http2.Http2CodecUtil;
import java.io.IOException;
import java.util.logging.Level;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Reader$ContinuationSource implements Source {
    private int flags;
    private int left;
    private int length;
    private int padding;
    private final BufferedSource source;
    private int streamId;

    public Http2Reader$ContinuationSource(BufferedSource bufferedSource) {
        bufferedSource.getClass();
        this.source = bufferedSource;
    }

    private final void readContinuationHeader() throws IOException {
        int i = this.streamId;
        int medium = Util.readMedium(this.source);
        this.left = medium;
        this.length = medium;
        int iAnd = Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
        this.flags = Util.and(this.source.readByte(), DnsRecord.CLASS_ANY);
        Http2Reader$Companion http2Reader$Companion = Http2Reader.Companion;
        if (http2Reader$Companion.getLogger().isLoggable(Level.FINE)) {
            http2Reader$Companion.getLogger().fine(Http2.INSTANCE.frameLog(true, this.streamId, this.length, iAnd, this.flags));
        }
        int i2 = this.source.readInt() & Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE;
        this.streamId = i2;
        if (iAnd == 9) {
            if (i2 == i) {
                return;
            }
            sk5.a("TYPE_CONTINUATION streamId changed");
        } else {
            throw new IOException(iAnd + " != TYPE_CONTINUATION");
        }
    }

    public final int getFlags() {
        return this.flags;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getLength() {
        return this.length;
    }

    public final int getPadding() {
        return this.padding;
    }

    public final int getStreamId() {
        return this.streamId;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        while (true) {
            int i = this.left;
            BufferedSource bufferedSource = this.source;
            if (i != 0) {
                long j2 = bufferedSource.read(buffer, Math.min(j, i));
                if (j2 == -1) {
                    return -1L;
                }
                this.left -= (int) j2;
                return j2;
            }
            bufferedSource.skip(this.padding);
            this.padding = 0;
            if ((this.flags & 4) != 0) {
                return -1L;
            }
            readContinuationHeader();
        }
    }

    public final void setFlags(int i) {
        this.flags = i;
    }

    public final void setLeft(int i) {
        this.left = i;
    }

    public final void setLength(int i) {
        this.length = i;
    }

    public final void setPadding(int i) {
        this.padding = i;
    }

    public final void setStreamId(int i) {
        this.streamId = i;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.source.timeout();
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
    }
}
