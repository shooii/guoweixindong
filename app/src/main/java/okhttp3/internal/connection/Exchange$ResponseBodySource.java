package okhttp3.internal.connection;

import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;
import okio.ForwardingSource;
import okio.Source;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Exchange$ResponseBodySource extends ForwardingSource {
    private long bytesReceived;
    private boolean closed;
    private boolean completed;
    private final long contentLength;
    private boolean invokeStartEvent;
    final /* synthetic */ Exchange this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Exchange$ResponseBodySource(Exchange exchange, Source source, long j) {
        super(source);
        source.getClass();
        this.this$0 = exchange;
        this.contentLength = j;
        this.invokeStartEvent = true;
        if (j == 0) {
            complete(null);
        }
    }

    @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        this.closed = true;
        try {
            super.close();
            complete(null);
        } catch (IOException e) {
            throw complete(e);
        }
    }

    public final <E extends IOException> E complete(E e) {
        if (this.completed) {
            return e;
        }
        this.completed = true;
        if (e == null && this.invokeStartEvent) {
            this.invokeStartEvent = false;
            this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
        }
        return (E) this.this$0.bodyComplete(this.bytesReceived, true, false, e);
    }

    @Override // okio.ForwardingSource, okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (this.closed) {
            uk5.a("closed");
            return 0L;
        }
        try {
            long j2 = delegate().read(buffer, j);
            if (this.invokeStartEvent) {
                this.invokeStartEvent = false;
                this.this$0.getEventListener$okhttp().responseBodyStart(this.this$0.getCall$okhttp());
            }
            if (j2 == -1) {
                complete(null);
                return -1L;
            }
            long j3 = this.bytesReceived + j2;
            long j4 = this.contentLength;
            if (j4 != -1 && j3 > j4) {
                throw new ProtocolException("expected " + this.contentLength + " bytes but received " + j3);
            }
            this.bytesReceived = j3;
            if (j3 == j4) {
                complete(null);
            }
            return j2;
        } catch (IOException e) {
            throw complete(e);
        }
    }
}
