package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2LocalFlowController$2 implements DefaultHttp2LocalFlowController$FlowState {
    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public boolean consumeBytes(int i) throws Http2Exception {
        return false;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void endOfStream(boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int initialWindowSize() {
        return 0;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void receiveFlowControlledFrame(int i) throws Http2Exception {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int unconsumedBytes() {
        return 0;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void window(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int windowSize() {
        return 0;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public float windowUpdateRatio() {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void windowUpdateRatio(float f) {
        throw new UnsupportedOperationException();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void incrementFlowControlWindows(int i) throws Http2Exception {
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void incrementInitialStreamWindow(int i) {
    }
}
