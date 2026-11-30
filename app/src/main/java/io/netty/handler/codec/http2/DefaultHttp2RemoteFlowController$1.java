package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2RemoteFlowController$1 extends Http2ConnectionAdapter {
    final /* synthetic */ DefaultHttp2RemoteFlowController this$0;

    public DefaultHttp2RemoteFlowController$1(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        this.this$0 = defaultHttp2RemoteFlowController;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamActive(Http2Stream http2Stream) {
        DefaultHttp2RemoteFlowController.access$300(this.this$0).windowSize(DefaultHttp2RemoteFlowController.access$100(this.this$0, http2Stream), DefaultHttp2RemoteFlowController.access$200(this.this$0));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamAdded(Http2Stream http2Stream) {
        http2Stream.setProperty(DefaultHttp2RemoteFlowController.access$000(this.this$0), new DefaultHttp2RemoteFlowController$FlowState(this.this$0, http2Stream));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        DefaultHttp2RemoteFlowController.access$100(this.this$0, http2Stream).cancel(Http2Error.STREAM_CLOSED, null);
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamHalfClosed(Http2Stream http2Stream) {
        if (Http2Stream$State.HALF_CLOSED_LOCAL == http2Stream.state()) {
            DefaultHttp2RemoteFlowController.access$100(this.this$0, http2Stream).cancel(Http2Error.STREAM_CLOSED, null);
        }
    }
}
