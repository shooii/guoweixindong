package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor extends DefaultHttp2RemoteFlowController$WritabilityMonitor implements Http2StreamVisitor {
    private final Http2RemoteFlowController$Listener listener;
    final /* synthetic */ DefaultHttp2RemoteFlowController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultHttp2RemoteFlowController$ListenerWritabilityMonitor(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController, Http2RemoteFlowController$Listener http2RemoteFlowController$Listener) {
        super(defaultHttp2RemoteFlowController, null);
        this.this$0 = defaultHttp2RemoteFlowController;
        this.listener = http2RemoteFlowController$Listener;
    }

    private void checkAllWritabilityChanged() throws Http2Exception {
        DefaultHttp2RemoteFlowController.access$800(this.this$0).markedWritability(isWritableConnection());
        DefaultHttp2RemoteFlowController.access$1100(this.this$0).forEachActiveStream(this);
    }

    private void checkConnectionThenStreamWritabilityChanged(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) throws Http2Exception {
        if (isWritableConnection() != DefaultHttp2RemoteFlowController.access$800(this.this$0).markedWritability()) {
            checkAllWritabilityChanged();
        } else if (isWritable(defaultHttp2RemoteFlowController$FlowState) != defaultHttp2RemoteFlowController$FlowState.markedWritability()) {
            notifyWritabilityChanged(defaultHttp2RemoteFlowController$FlowState);
        }
    }

    private void checkStateWritability(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) throws Http2Exception {
        if (isWritable(defaultHttp2RemoteFlowController$FlowState) != defaultHttp2RemoteFlowController$FlowState.markedWritability()) {
            if (defaultHttp2RemoteFlowController$FlowState == DefaultHttp2RemoteFlowController.access$800(this.this$0)) {
                checkAllWritabilityChanged();
            } else {
                notifyWritabilityChanged(defaultHttp2RemoteFlowController$FlowState);
            }
        }
    }

    private void notifyWritabilityChanged(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) {
        defaultHttp2RemoteFlowController$FlowState.markedWritability(!defaultHttp2RemoteFlowController$FlowState.markedWritability());
        try {
            this.listener.writabilityChanged(DefaultHttp2RemoteFlowController$FlowState.access$1300(defaultHttp2RemoteFlowController$FlowState));
        } catch (Throwable th) {
            DefaultHttp2RemoteFlowController.access$1400().error("Caught Throwable from listener.writabilityChanged", th);
        }
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void channelWritabilityChange() throws Http2Exception {
        if (DefaultHttp2RemoteFlowController.access$800(this.this$0).markedWritability() != DefaultHttp2RemoteFlowController.access$1200(this.this$0)) {
            checkAllWritabilityChanged();
        }
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void enqueueFrame(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) throws Http2Exception {
        super.enqueueFrame(defaultHttp2RemoteFlowController$FlowState, http2RemoteFlowController$FlowControlled);
        checkConnectionThenStreamWritabilityChanged(defaultHttp2RemoteFlowController$FlowState);
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void incrementWindowSize(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, int i) throws Http2Exception {
        super.incrementWindowSize(defaultHttp2RemoteFlowController$FlowState, i);
        checkStateWritability(defaultHttp2RemoteFlowController$FlowState);
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void initialWindowSize(int i) throws Http2Exception {
        super.initialWindowSize(i);
        if (isWritableConnection()) {
            checkAllWritabilityChanged();
        }
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void stateCancelled(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) {
        try {
            checkConnectionThenStreamWritabilityChanged(defaultHttp2RemoteFlowController$FlowState);
        } catch (Http2Exception e) {
            uy4.a("Caught unexpected exception from checkAllWritabilityChanged", e);
        }
    }

    @Override // io.netty.handler.codec.http2.Http2StreamVisitor
    public boolean visit(Http2Stream http2Stream) throws Http2Exception {
        DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowStateAccess$100 = DefaultHttp2RemoteFlowController.access$100(this.this$0, http2Stream);
        if (isWritable(defaultHttp2RemoteFlowController$FlowStateAccess$100) == defaultHttp2RemoteFlowController$FlowStateAccess$100.markedWritability()) {
            return true;
        }
        notifyWritabilityChanged(defaultHttp2RemoteFlowController$FlowStateAccess$100);
        return true;
    }

    @Override // io.netty.handler.codec.http2.DefaultHttp2RemoteFlowController$WritabilityMonitor
    public void windowSize(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, int i) {
        super.windowSize(defaultHttp2RemoteFlowController$FlowState, i);
        try {
            checkStateWritability(defaultHttp2RemoteFlowController$FlowState);
        } catch (Http2Exception e) {
            uy4.a("Caught unexpected exception from window", e);
        }
    }
}
