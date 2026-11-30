package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2MultiplexHandler$3 implements Http2FrameStreamVisitor {
    final /* synthetic */ Http2MultiplexHandler this$0;
    final /* synthetic */ Http2GoAwayFrame val$goAwayFrame;
    final /* synthetic */ boolean val$server;

    public Http2MultiplexHandler$3(Http2MultiplexHandler http2MultiplexHandler, Http2GoAwayFrame http2GoAwayFrame, boolean z) {
        this.this$0 = http2MultiplexHandler;
        this.val$goAwayFrame = http2GoAwayFrame;
        this.val$server = z;
    }

    @Override // io.netty.handler.codec.http2.Http2FrameStreamVisitor
    public boolean visit(Http2FrameStream http2FrameStream) {
        int iId = http2FrameStream.id();
        if (iId <= this.val$goAwayFrame.lastStreamId() || !Http2CodecUtil.isStreamIdValid(iId, this.val$server)) {
            return true;
        }
        ((AbstractHttp2StreamChannel) ((Http2FrameCodec$DefaultHttp2FrameStream) http2FrameStream).attachment).pipeline().fireUserEventTriggered(this.val$goAwayFrame.retainedDuplicate());
        return true;
    }
}
