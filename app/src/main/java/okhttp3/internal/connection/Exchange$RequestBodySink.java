package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Exchange$RequestBodySink extends ForwardingSink {
    private long bytesReceived;
    private boolean closed;
    private boolean completed;
    private final long contentLength;
    final /* synthetic */ Exchange this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Exchange$RequestBodySink(Exchange exchange, Sink sink, long j) {
        super(sink);
        sink.getClass();
        this.this$0 = exchange;
        this.contentLength = j;
    }

    private final <E extends IOException> E complete(E e) {
        if (this.completed) {
            return e;
        }
        this.completed = true;
        return (E) this.this$0.bodyComplete(this.bytesReceived, false, true, e);
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        long j = this.contentLength;
        if (j != -1 && this.bytesReceived != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            super.close();
            complete(null);
        } catch (IOException e) {
            throw complete(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e) {
            throw complete(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (this.closed) {
            uk5.a("closed");
            return;
        }
        long j2 = this.contentLength;
        if (j2 == -1 || this.bytesReceived + j <= j2) {
            try {
                super.write(buffer, j);
                this.bytesReceived += j;
                return;
            } catch (IOException e) {
                throw complete(e);
            }
        }
        throw new ProtocolException("expected " + this.contentLength + " bytes but received " + (this.bytesReceived + j));
    }
}
