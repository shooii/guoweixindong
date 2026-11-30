package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Http2FrameCodec$Http2RemoteFlowControllerListener implements Http2RemoteFlowController$Listener {
    final /* synthetic */ Http2FrameCodec this$0;

    private Http2FrameCodec$Http2RemoteFlowControllerListener(Http2FrameCodec http2FrameCodec) {
        this.this$0 = http2FrameCodec;
    }

    @Override // io.netty.handler.codec.http2.Http2RemoteFlowController$Listener
    public void writabilityChanged(Http2Stream http2Stream) {
        Http2FrameCodec$DefaultHttp2FrameStream http2FrameCodec$DefaultHttp2FrameStream = (Http2FrameCodec$DefaultHttp2FrameStream) http2Stream.getProperty(this.this$0.streamKey);
        if (http2FrameCodec$DefaultHttp2FrameStream == null) {
            return;
        }
        Http2FrameCodec http2FrameCodec = this.this$0;
        Http2FrameCodec.access$800(http2FrameCodec, http2FrameCodec.ctx, http2FrameCodec$DefaultHttp2FrameStream, ((Http2RemoteFlowController) http2FrameCodec.connection().remote().flowController()).isWritable(http2Stream));
    }

    public /* synthetic */ Http2FrameCodec$Http2RemoteFlowControllerListener(Http2FrameCodec http2FrameCodec, Http2FrameCodec$1 http2FrameCodec$1) {
        this(http2FrameCodec);
    }
}
