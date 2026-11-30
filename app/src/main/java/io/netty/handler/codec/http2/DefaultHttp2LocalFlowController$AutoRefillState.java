package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2LocalFlowController$AutoRefillState extends DefaultHttp2LocalFlowController$DefaultState {
    final /* synthetic */ DefaultHttp2LocalFlowController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2LocalFlowController$AutoRefillState(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController, Http2Stream http2Stream, int i) {
        super(defaultHttp2LocalFlowController, http2Stream, i);
        this.this$0 = defaultHttp2LocalFlowController;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public boolean consumeBytes(int i) throws Http2Exception {
        return false;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$DefaultState, io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void receiveFlowControlledFrame(int i) throws Http2Exception {
        super.receiveFlowControlledFrame(i);
        super.consumeBytes(i);
    }
}
