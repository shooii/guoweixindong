package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2MultiplexCodec$1 implements Http2FrameStreamVisitor {
    final /* synthetic */ Http2MultiplexCodec this$0;
    final /* synthetic */ Http2GoAwayFrame val$goAwayFrame;

    public Http2MultiplexCodec$1(Http2MultiplexCodec http2MultiplexCodec, Http2GoAwayFrame http2GoAwayFrame) {
        this.this$0 = http2MultiplexCodec;
        this.val$goAwayFrame = http2GoAwayFrame;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
    public boolean visit(Http2FrameStream http2FrameStream) {
        int iId = http2FrameStream.id();
        AbstractHttp2StreamChannel abstractHttp2StreamChannel = (AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStream).attachment;
        if (iId <= this.val$goAwayFrame.lastStreamId() || !this.this$0.connection().local().isValidStreamId(iId)) {
            return true;
        }
        abstractHttp2StreamChannel.pipeline().fireUserEventTriggered(this.val$goAwayFrame.retainedDuplicate());
        return true;
    }
}
