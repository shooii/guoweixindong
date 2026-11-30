package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2Connection$DefaultPropertyKey implements Http2Connection$PropertyKey {
    final int index;
    final /* synthetic */ DefaultHttp2Connection this$0;

    public DefaultHttp2Connection$DefaultPropertyKey(DefaultHttp2Connection defaultHttp2Connection, int i) {
        this.this$0 = defaultHttp2Connection;
        this.index = i;
    }

    public DefaultHttp2Connection$DefaultPropertyKey verifyConnection(Http2Connection http2Connection) {
        if (http2Connection == this.this$0) {
            return this;
        }
        xm5.a("Using a key that was not created by this connection");
        return null;
    }
}
