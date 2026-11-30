package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Connection$1 implements Http2StreamVisitor {
    final /* synthetic */ DefaultHttp2Connection this$0;
    final /* synthetic */ DefaultHttp2Connection$DefaultEndpoint val$endpoint;
    final /* synthetic */ int val$lastKnownStream;

    public DefaultHttp2Connection$1(DefaultHttp2Connection defaultHttp2Connection, int i, DefaultHttp2Connection$DefaultEndpoint defaultHttp2Connection$DefaultEndpoint) {
        this.this$0 = defaultHttp2Connection;
        this.val$lastKnownStream = i;
        this.val$endpoint = defaultHttp2Connection$DefaultEndpoint;
    }

    @Override // io.netty.handler.codec.http2.Http2StreamVisitor
    public boolean visit(Http2Stream http2Stream) {
        if (http2Stream.id() <= this.val$lastKnownStream || !this.val$endpoint.isValidStreamId(http2Stream.id())) {
            return true;
        }
        http2Stream.close();
        return true;
    }
}
