package okhttp3.internal.http1;

import java.io.IOException;
import okio.Buffer;
import okio.ForwardingTimeout;
import okio.Source;
import okio.Timeout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class Http1ExchangeCodec$AbstractSource implements Source {
    private boolean closed;
    final /* synthetic */ Http1ExchangeCodec this$0;
    private final ForwardingTimeout timeout;

    public Http1ExchangeCodec$AbstractSource(Http1ExchangeCodec http1ExchangeCodec) {
        this.this$0 = http1ExchangeCodec;
        this.timeout = new ForwardingTimeout(Http1ExchangeCodec.access$getSource$p(http1ExchangeCodec).timeout());
    }

    public final boolean getClosed() {
        return this.closed;
    }

    public final ForwardingTimeout getTimeout() {
        return this.timeout;
    }

    @Override // okio.Source
    public long read(Buffer buffer, long j) throws IOException {
        buffer.getClass();
        try {
            return Http1ExchangeCodec.access$getSource$p(this.this$0).read(buffer, j);
        } catch (IOException e) {
            this.this$0.getConnection().noNewExchanges$okhttp();
            responseBodyComplete();
            throw e;
        }
    }

    public final void responseBodyComplete() {
        if (Http1ExchangeCodec.access$getState$p(this.this$0) == 6) {
            return;
        }
        int iAccess$getState$p = Http1ExchangeCodec.access$getState$p(this.this$0);
        Http1ExchangeCodec http1ExchangeCodec = this.this$0;
        if (iAccess$getState$p != 5) {
            ci2.a("state: ", Http1ExchangeCodec.access$getState$p(http1ExchangeCodec));
        } else {
            Http1ExchangeCodec.access$detachTimeout(http1ExchangeCodec, this.timeout);
            Http1ExchangeCodec.access$setState$p(this.this$0, 6);
        }
    }

    public final void setClosed(boolean z) {
        this.closed = z;
    }

    @Override // okio.Source
    public Timeout timeout() {
        return this.timeout;
    }
}
