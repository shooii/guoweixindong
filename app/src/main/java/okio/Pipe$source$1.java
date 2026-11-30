package okio;

import defpackage.y55;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Pipe$source$1 implements Source {
    final /* synthetic */ Pipe this$0;
    private final Timeout timeout = new Timeout();

    public Pipe$source$1(Pipe pipe) {
        this.this$0 = pipe;
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ReentrantLock lock = this.this$0.getLock();
        Pipe pipe = this.this$0;
        lock.lock();
        try {
            pipe.setSourceClosed$okio(true);
            pipe.getCondition().signalAll();
            y55 y55Var = y55.a;
        } finally {
            lock.unlock();
        }
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) {
        buffer.getClass();
        ReentrantLock lock = this.this$0.getLock();
        Pipe pipe = this.this$0;
        lock.lock();
        try {
            if (pipe.getSourceClosed$okio()) {
                throw new IllegalStateException("closed");
            }
            if (pipe.getCanceled$okio()) {
                throw new IOException("canceled");
            }
            while (pipe.getBuffer$okio().size() == 0) {
                if (pipe.getSinkClosed$okio()) {
                    lock.unlock();
                    return -1L;
                }
                this.timeout.awaitSignal(pipe.getCondition());
                if (pipe.getCanceled$okio()) {
                    throw new IOException("canceled");
                }
            }
            long j2 = pipe.getBuffer$okio().read(buffer, j);
            pipe.getCondition().signalAll();
            lock.unlock();
            return j2;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }
}
