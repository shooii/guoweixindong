package okhttp3.internal.http1;

import java.io.IOException;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.Sink;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http1ExchangeCodec$KnownLengthSink implements Sink {
    private boolean closed;
    final /* synthetic */ Http1ExchangeCodec this$0;
    private final ForwardingTimeout timeout;

    public Http1ExchangeCodec$KnownLengthSink(Http1ExchangeCodec http1ExchangeCodec) {
        this.this$0 = http1ExchangeCodec;
        this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSink$p(http1ExchangeCodec).timeout());
    }

    @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        Http1ExchangeCodec.access$detachTimeout(this.this$0, this.timeout);
        Http1ExchangeCodec.access$setState$p(this.this$0, 3);
    }

    @Override // okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (this.closed) {
            return;
        }
        Http1ExchangeCodec.access$getSink$p(this.this$0).flush();
    }

    @Override // okio.Sink
    public Timeout timeout() {
        return this.timeout;
    }

    @Override // okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        if (this.closed) {
            uk5.a("closed");
        } else {
            Util.checkOffsetAndCount(buffer.size(), 0L, j);
            Http1ExchangeCodec.access$getSink$p(this.this$0).write(buffer, j);
        }
    }
}
