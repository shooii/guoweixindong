package okhttp3.internal.http2;

import defpackage.l21;
import defpackage.ts0;
import defpackage.y55;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Stream$FramingSink implements Sink {
    private boolean closed;
    private boolean finished;
    private final Buffer sendBuffer;
    final /* synthetic */ Http2Stream this$0;
    private Headers trailers;

    public Http2Stream$FramingSink(Http2Stream http2Stream, boolean z) {
        this.this$0 = http2Stream;
        this.finished = z;
        this.sendBuffer = new Buffer();
    }

    private final void emitFrame(boolean z) throws IOException {
        long jMin;
        boolean z2;
        Http2Stream http2Stream = this.this$0;
        synchronized (http2Stream) {
            try {
                http2Stream.getWriteTimeout$okhttp().enter();
                while (http2Stream.getWriteBytesTotal() >= http2Stream.getWriteBytesMaximum() && !this.finished && !this.closed && http2Stream.getErrorCode$okhttp() == null) {
                    try {
                        http2Stream.waitForIo$okhttp();
                    } catch (Throwable th) {
                        http2Stream.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                        throw th;
                    }
                }
                http2Stream.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
                http2Stream.checkOutNotClosed$okhttp();
                jMin = Math.min(http2Stream.getWriteBytesMaximum() - http2Stream.getWriteBytesTotal(), this.sendBuffer.size());
                http2Stream.setWriteBytesTotal$okhttp(http2Stream.getWriteBytesTotal() + jMin);
                z2 = z && jMin == this.sendBuffer.size();
                y55 y55Var = y55.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.this$0.getWriteTimeout$okhttp().enter();
        try {
            this.this$0.getConnection().writeData(this.this$0.getId(), z2, this.sendBuffer, jMin);
        } finally {
            this.this$0.getWriteTimeout$okhttp().exitAndThrowIfTimedOut();
        }
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Http2Stream http2Stream = this.this$0;
        if (Util.assertionsEnabled && Thread.holdsLock(http2Stream)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", http2Stream);
            return;
        }
        Http2Stream http2Stream2 = this.this$0;
        synchronized (http2Stream2) {
            if (this.closed) {
                return;
            }
            boolean z = http2Stream2.getErrorCode$okhttp() == null;
            y55 y55Var = y55.a;
            if (!this.this$0.getSink$okhttp().finished) {
                boolean z2 = this.sendBuffer.size() > 0;
                if (this.trailers != null) {
                    while (this.sendBuffer.size() > 0) {
                        emitFrame(false);
                    }
                    Http2Connection connection = this.this$0.getConnection();
                    int id = this.this$0.getId();
                    Headers headers = this.trailers;
                    headers.getClass();
                    connection.writeHeaders$okhttp(id, z, Util.toHeaderList(headers));
                } else if (z2) {
                    while (this.sendBuffer.size() > 0) {
                        emitFrame(true);
                    }
                } else if (z) {
                    this.this$0.getConnection().writeData(this.this$0.getId(), true, null, 0L);
                }
            }
            synchronized (this.this$0) {
                this.closed = true;
                y55 y55Var2 = y55.a;
            }
            this.this$0.getConnection().flush();
            this.this$0.cancelStreamIfNecessary$okhttp();
        }
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        Http2Stream http2Stream = this.this$0;
        if (Util.assertionsEnabled && Thread.holdsLock(http2Stream)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", http2Stream);
            return;
        }
        Http2Stream http2Stream2 = this.this$0;
        synchronized (http2Stream2) {
            http2Stream2.checkOutNotClosed$okhttp();
            y55 y55Var = y55.a;
        }
        while (this.sendBuffer.size() > 0) {
            emitFrame(false);
            this.this$0.getConnection().flush();
        }
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final boolean getFinished() {
        return this.finished;
    }

    public final Headers getTrailers() {
        return this.trailers;
    }

    public final void setClosed(boolean z) {
        this.closed = z;
    }

    public final void setFinished(boolean z) {
        this.finished = z;
    }

    public final void setTrailers(Headers headers) {
        this.trailers = headers;
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.this$0.getWriteTimeout$okhttp();
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        Http2Stream http2Stream = this.this$0;
        if (Util.assertionsEnabled && Thread.holdsLock(http2Stream)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", http2Stream);
            return;
        }
        this.sendBuffer.write(buffer, j);
        while (this.sendBuffer.size() >= 16384) {
            emitFrame(false);
        }
    }

    public /* synthetic */ Http2Stream$FramingSink(Http2Stream http2Stream, boolean z, int i, ts0 ts0Var) {
        this(http2Stream, (i & 1) != 0 ? false : z);
    }
}
