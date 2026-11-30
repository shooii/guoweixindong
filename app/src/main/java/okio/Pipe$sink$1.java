package okio;

import defpackage.y55;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Pipe$sink$1 implements Sink {
    final /* synthetic */ Pipe this$0;
    private final Timeout timeout = new Timeout();

    public Pipe$sink$1(Pipe pipe) {
        this.this$0 = pipe;
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        boolean zHasDeadline;
        ReentrantLock lock = this.this$0.getLock();
        Pipe pipe = this.this$0;
        lock.lock();
        try {
            if (pipe.getSinkClosed$okio()) {
                lock.unlock();
                return;
            }
            Sink foldedSink$okio = pipe.getFoldedSink$okio();
            if (foldedSink$okio == null) {
                if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                    throw new IOException("source is closed");
                }
                pipe.setSinkClosed$okio(true);
                pipe.getCondition().signalAll();
                foldedSink$okio = null;
            }
            y55 y55Var = y55.a;
            lock.unlock();
            if (foldedSink$okio != null) {
                Pipe pipe2 = this.this$0;
                Timeout timeout = foldedSink$okio.timeout();
                Timeout timeout2 = pipe2.sink().timeout();
                long jTimeoutNanos = timeout.timeoutNanos();
                long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                timeout.timeout(jMinTimeout, timeUnit);
                if (!timeout.hasDeadline()) {
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                    }
                    try {
                        foldedSink$okio.close();
                        if (zHasDeadline) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        timeout.timeout(jTimeoutNanos, timeUnit);
                        if (timeout2.hasDeadline()) {
                            timeout.clearDeadline();
                        }
                    }
                }
                long jDeadlineNanoTime = timeout.deadlineNanoTime();
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                }
                try {
                    foldedSink$okio.close();
                } finally {
                    timeout.timeout(jTimeoutNanos, timeUnit);
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(jDeadlineNanoTime);
                    }
                }
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() {
        boolean zHasDeadline;
        ReentrantLock lock = this.this$0.getLock();
        Pipe pipe = this.this$0;
        lock.lock();
        try {
            if (pipe.getSinkClosed$okio()) {
                throw new IllegalStateException("closed");
            }
            if (pipe.getCanceled$okio()) {
                throw new IOException("canceled");
            }
            Sink foldedSink$okio = pipe.getFoldedSink$okio();
            if (foldedSink$okio == null) {
                if (pipe.getSourceClosed$okio() && pipe.getBuffer$okio().size() > 0) {
                    throw new IOException("source is closed");
                }
                foldedSink$okio = null;
            }
            y55 y55Var = y55.a;
            lock.unlock();
            if (foldedSink$okio != null) {
                Pipe pipe2 = this.this$0;
                Timeout timeout = foldedSink$okio.timeout();
                Timeout timeout2 = pipe2.sink().timeout();
                long jTimeoutNanos = timeout.timeoutNanos();
                long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                timeout.timeout(jMinTimeout, timeUnit);
                if (!timeout.hasDeadline()) {
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                    }
                    try {
                        foldedSink$okio.flush();
                        if (zHasDeadline) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        timeout.timeout(jTimeoutNanos, timeUnit);
                        if (timeout2.hasDeadline()) {
                            timeout.clearDeadline();
                        }
                    }
                }
                long jDeadlineNanoTime = timeout.deadlineNanoTime();
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                }
                try {
                    foldedSink$okio.flush();
                } finally {
                    timeout.timeout(jTimeoutNanos, timeUnit);
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(jDeadlineNanoTime);
                    }
                }
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.timeout;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) {
        Sink foldedSink$okio;
        boolean zHasDeadline;
        buffer.getClass();
        ReentrantLock lock = this.this$0.getLock();
        Pipe pipe = this.this$0;
        lock.lock();
        try {
            if (pipe.getSinkClosed$okio()) {
                throw new IllegalStateException("closed");
            }
            if (pipe.getCanceled$okio()) {
                throw new IOException("canceled");
            }
            while (true) {
                if (j <= 0) {
                    foldedSink$okio = null;
                    break;
                }
                foldedSink$okio = pipe.getFoldedSink$okio();
                if (foldedSink$okio != null) {
                    break;
                }
                if (pipe.getSourceClosed$okio()) {
                    throw new IOException("source is closed");
                }
                long maxBufferSize$okio = pipe.getMaxBufferSize$okio() - pipe.getBuffer$okio().size();
                if (maxBufferSize$okio == 0) {
                    this.timeout.awaitSignal(pipe.getCondition());
                    if (pipe.getCanceled$okio()) {
                        throw new IOException("canceled");
                    }
                } else {
                    long jMin = Math.min(maxBufferSize$okio, j);
                    pipe.getBuffer$okio().write(buffer, jMin);
                    j -= jMin;
                    pipe.getCondition().signalAll();
                }
            }
            y55 y55Var = y55.a;
            lock.unlock();
            if (foldedSink$okio != null) {
                Pipe pipe2 = this.this$0;
                Timeout timeout = foldedSink$okio.timeout();
                Timeout timeout2 = pipe2.sink().timeout();
                long jTimeoutNanos = timeout.timeoutNanos();
                long jMinTimeout = Timeout.Companion.minTimeout(timeout2.timeoutNanos(), timeout.timeoutNanos());
                TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                timeout.timeout(jMinTimeout, timeUnit);
                if (!timeout.hasDeadline()) {
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(timeout2.deadlineNanoTime());
                    }
                    try {
                        foldedSink$okio.write(buffer, j);
                        if (zHasDeadline) {
                            return;
                        } else {
                            return;
                        }
                    } finally {
                        timeout.timeout(jTimeoutNanos, timeUnit);
                        if (timeout2.hasDeadline()) {
                            timeout.clearDeadline();
                        }
                    }
                }
                long jDeadlineNanoTime = timeout.deadlineNanoTime();
                if (timeout2.hasDeadline()) {
                    timeout.deadlineNanoTime(Math.min(timeout.deadlineNanoTime(), timeout2.deadlineNanoTime()));
                }
                try {
                    foldedSink$okio.write(buffer, j);
                } finally {
                    timeout.timeout(jTimeoutNanos, timeUnit);
                    if (timeout2.hasDeadline()) {
                        timeout.deadlineNanoTime(jDeadlineNanoTime);
                    }
                }
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }
}
