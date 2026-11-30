package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DefaultHttp2LocalFlowController$FlowState {
    boolean consumeBytes(int i) throws Http2Exception;

    void endOfStream(boolean z);

    void incrementFlowControlWindows(int i) throws Http2Exception;

    void incrementInitialStreamWindow(int i);

    int initialWindowSize();

    void receiveFlowControlledFrame(int i) throws Http2Exception;

    int unconsumedBytes();

    void window(int i);

    int windowSize();

    float windowUpdateRatio();

    void windowUpdateRatio(float f);

    boolean writeWindowUpdateIfNeeded() throws Http2Exception;
}
