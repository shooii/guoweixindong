package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2LocalFlowController$DefaultState implements DefaultHttp2LocalFlowController$FlowState {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private boolean endOfStream;
    private int initialStreamWindowSize;
    private int lowerBound;
    private int processedWindow;
    private final Http2Stream stream;
    private float streamWindowUpdateRatio;
    final /* synthetic */ DefaultHttp2LocalFlowController this$0;
    private int window;

    public DefaultHttp2LocalFlowController$DefaultState(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController, Http2Stream http2Stream, int i) {
        this.this$0 = defaultHttp2LocalFlowController;
        this.stream = http2Stream;
        window(i);
        this.streamWindowUpdateRatio = DefaultHttp2LocalFlowController.access$600(defaultHttp2LocalFlowController);
    }

    private void returnProcessedBytes(int i) throws Http2Exception {
        int i2 = this.processedWindow;
        if (i2 - i < this.window) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d", Integer.valueOf(this.stream.id()));
        }
        this.processedWindow = i2 - i;
    }

    private void writeWindowUpdate() throws Http2Exception {
        int i = this.initialStreamWindowSize - this.processedWindow;
        try {
            incrementFlowControlWindows(i);
            DefaultHttp2LocalFlowController.access$800(this.this$0).writeWindowUpdate(DefaultHttp2LocalFlowController.access$400(this.this$0), this.stream.id(), i, DefaultHttp2LocalFlowController.access$400(this.this$0).newPromise());
        } catch (Throwable th) {
            throw Http2Exception.connectionError(Http2Error.INTERNAL_ERROR, th, "Attempting to return too many bytes for stream %d", Integer.valueOf(this.stream.id()));
        }
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public boolean consumeBytes(int i) throws Http2Exception {
        returnProcessedBytes(i);
        return writeWindowUpdateIfNeeded();
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void endOfStream(boolean z) {
        this.endOfStream = z;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void incrementFlowControlWindows(int i) throws Http2Exception {
        if (i > 0 && this.window > Http2CodecUtil.MAX_INITIAL_WINDOW_SIZE - i) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window overflowed for stream: %d", Integer.valueOf(this.stream.id()));
        }
        this.window += i;
        this.processedWindow += i;
        this.lowerBound = Math.min(i, 0);
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void incrementInitialStreamWindow(int i) {
        int iMin = (int) Math.min(2147483647L, Math.max(0L, ((long) this.initialStreamWindowSize) + ((long) i)));
        int i2 = this.initialStreamWindowSize;
        this.initialStreamWindowSize = i2 + (iMin - i2);
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int initialWindowSize() {
        return this.initialStreamWindowSize;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void receiveFlowControlledFrame(int i) throws Http2Exception {
        int i2 = this.window - i;
        this.window = i2;
        if (i2 < this.lowerBound) {
            throw Http2Exception.streamError(this.stream.id(), Http2Error.FLOW_CONTROL_ERROR, "Flow control window exceeded for stream: %d", Integer.valueOf(this.stream.id()));
        }
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int unconsumedBytes() {
        return this.processedWindow - this.window;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void window(int i) {
        this.initialStreamWindowSize = i;
        this.processedWindow = i;
        this.window = i;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public int windowSize() {
        return this.window;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public float windowUpdateRatio() {
        return this.streamWindowUpdateRatio;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public boolean writeWindowUpdateIfNeeded() throws Http2Exception {
        if (!this.endOfStream && this.initialStreamWindowSize > 0 && !DefaultHttp2LocalFlowController.access$700(this.stream)) {
            if (this.processedWindow <= ((int) (this.initialStreamWindowSize * this.streamWindowUpdateRatio))) {
                writeWindowUpdate();
                return true;
            }
        }
        return false;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2LocalFlowController$FlowState
    public void windowUpdateRatio(float f) {
        this.streamWindowUpdateRatio = f;
    }
}
