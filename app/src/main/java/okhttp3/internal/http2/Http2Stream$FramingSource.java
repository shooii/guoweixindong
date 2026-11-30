package okhttp3.internal.http2;

import defpackage.l21;
import defpackage.lt3;
import defpackage.y55;
import java.io.IOException;
import okhttp3.Headers;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2Stream$FramingSource implements Source {
    private boolean closed;
    private boolean finished;
    private final long maxByteCount;
    final /* synthetic */ Http2Stream this$0;
    private Headers trailers;
    private final Buffer receiveBuffer = new Buffer();
    private final Buffer readBuffer = new Buffer();

    public Http2Stream$FramingSource(Http2Stream http2Stream, long j, boolean z) {
        this.this$0 = http2Stream;
        this.maxByteCount = j;
        this.finished = z;
    }

    private final void updateConnectionFlowControl(long j) {
        Http2Stream http2Stream = this.this$0;
        if (Util.assertionsEnabled && Thread.holdsLock(http2Stream)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", http2Stream);
        } else {
            this.this$0.getConnection().updateConnectionFlowControl$okhttp(j);
        }
    }

    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        long size;
        Http2Stream http2Stream = this.this$0;
        synchronized (http2Stream) {
            this.closed = true;
            size = this.readBuffer.size();
            this.readBuffer.clear();
            http2Stream.getClass();
            http2Stream.notifyAll();
            y55 y55Var = y55.a;
        }
        if (size > 0) {
            updateConnectionFlowControl(size);
        }
        this.this$0.cancelStreamIfNecessary$okhttp();
    }

    public final boolean getClosed$okhttp() {
        return this.closed;
    }

    public final boolean getFinished$okhttp() {
        return this.finished;
    }

    public final Buffer getReadBuffer() {
        return this.readBuffer;
    }

    public final Buffer getReceiveBuffer() {
        return this.receiveBuffer;
    }

    public final Headers getTrailers() {
        return this.trailers;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        IOException errorException$okhttp;
        boolean z;
        long j2;
        long j3;
        buffer.getClass();
        long j4 = 0;
        if (j < 0) {
            lt3.a("byteCount < 0: ", j);
            return 0L;
        }
        while (true) {
            Http2Stream http2Stream = this.this$0;
            synchronized (http2Stream) {
                http2Stream.getReadTimeout$okhttp().enter();
                try {
                    if (http2Stream.getErrorCode$okhttp() == null || this.finished) {
                        errorException$okhttp = null;
                    } else {
                        errorException$okhttp = http2Stream.getErrorException$okhttp();
                        if (errorException$okhttp == null) {
                            ErrorCode errorCode$okhttp = http2Stream.getErrorCode$okhttp();
                            errorCode$okhttp.getClass();
                            errorException$okhttp = new StreamResetException(errorCode$okhttp);
                        }
                    }
                    if (this.closed) {
                        throw new IOException("stream closed");
                    }
                    z = false;
                    if (this.readBuffer.size() > j4) {
                        Buffer buffer2 = this.readBuffer;
                        j3 = buffer2.read(buffer, Math.min(j, buffer2.size()));
                        http2Stream.setReadBytesTotal$okhttp(http2Stream.getReadBytesTotal() + j3);
                        long readBytesTotal = http2Stream.getReadBytesTotal() - http2Stream.getReadBytesAcknowledged();
                        if (errorException$okhttp == null) {
                            j2 = j4;
                            if (readBytesTotal >= http2Stream.getConnection().getOkHttpSettings().getInitialWindowSize() / 2) {
                                http2Stream.getConnection().writeWindowUpdateLater$okhttp(http2Stream.getId(), readBytesTotal);
                                http2Stream.setReadBytesAcknowledged$okhttp(http2Stream.getReadBytesTotal());
                            }
                        } else {
                            j2 = j4;
                        }
                    } else {
                        j2 = j4;
                        if (!this.finished && errorException$okhttp == null) {
                            http2Stream.waitForIo$okhttp();
                            z = true;
                        }
                        j3 = -1;
                    }
                    http2Stream.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                    y55 y55Var = y55.a;
                } catch (Throwable th) {
                    http2Stream.getReadTimeout$okhttp().exitAndThrowIfTimedOut();
                    throw th;
                }
            }
            if (!z) {
                if (j3 != -1) {
                    return j3;
                }
                if (errorException$okhttp == null) {
                    return -1L;
                }
                throw errorException$okhttp;
            }
            j4 = j2;
        }
    }

    public final void receive$okhttp(BufferedSource bufferedSource, long j) throws IOException {
        boolean z;
        boolean z2;
        bufferedSource.getClass();
        Http2Stream http2Stream = this.this$0;
        if (Util.assertionsEnabled && Thread.holdsLock(http2Stream)) {
            l21.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", http2Stream);
            return;
        }
        long j2 = j;
        while (j2 > 0) {
            synchronized (this.this$0) {
                z = this.finished;
                z2 = this.readBuffer.size() + j2 > this.maxByteCount;
                y55 y55Var = y55.a;
            }
            if (z2) {
                bufferedSource.skip(j2);
                this.this$0.closeLater(ErrorCode.FLOW_CONTROL_ERROR);
                return;
            }
            if (z) {
                bufferedSource.skip(j2);
                return;
            }
            long j3 = bufferedSource.read(this.receiveBuffer, j2);
            if (j3 == -1) {
                xk5.a();
                return;
            }
            j2 -= j3;
            Http2Stream http2Stream2 = this.this$0;
            synchronized (http2Stream2) {
                try {
                    if (this.closed) {
                        this.receiveBuffer.clear();
                    } else {
                        boolean z3 = this.readBuffer.size() == 0;
                        this.readBuffer.writeAll(this.receiveBuffer);
                        if (z3) {
                            http2Stream2.getClass();
                            http2Stream2.notifyAll();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        updateConnectionFlowControl(j);
    }

    public final void setClosed$okhttp(boolean z) {
        this.closed = z;
    }

    public final void setFinished$okhttp(boolean z) {
        this.finished = z;
    }

    public final void setTrailers(Headers headers) {
        this.trailers = headers;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.this$0.getReadTimeout$okhttp();
    }
}
