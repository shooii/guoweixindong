package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2MultiplexHandler$2 implements Http2FrameStreamVisitor {
    final /* synthetic */ Http2MultiplexHandler this$0;
    final /* synthetic */ Throwable val$cause;

    public Http2MultiplexHandler$2(Http2MultiplexHandler http2MultiplexHandler, Throwable th) {
        this.this$0 = http2MultiplexHandler;
        this.val$cause = th;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
    public boolean visit(Http2FrameStream http2FrameStream) {
        ((AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStream).attachment).pipeline().fireExceptionCaught(this.val$cause);
        return true;
    }
}
