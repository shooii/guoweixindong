package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2RemoteFlowController$WritabilityMonitor implements StreamByteDistributor$Writer {
    private boolean inWritePendingBytes;
    final /* synthetic */ DefaultHttp2RemoteFlowController this$0;
    private long totalPendingBytes;

    private DefaultHttp2RemoteFlowController$WritabilityMonitor(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController) {
        this.this$0 = defaultHttp2RemoteFlowController;
    }

    public void enqueueFrame(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, Http2RemoteFlowController$FlowControlled http2RemoteFlowController$FlowControlled) throws Http2Exception {
        defaultHttp2RemoteFlowController$FlowState.enqueueFrame(http2RemoteFlowController$FlowControlled);
    }

    public final void incrementPendingBytes(int i) {
        this.totalPendingBytes += (long) i;
    }

    public void incrementWindowSize(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, int i) throws Http2Exception {
        defaultHttp2RemoteFlowController$FlowState.incrementStreamWindow(i);
    }

    public void initialWindowSize(int i) throws Http2Exception {
        ObjectUtil.checkPositiveOrZero(i, "newWindowSize");
        int iAccess$200 = i - DefaultHttp2RemoteFlowController.access$200(this.this$0);
        DefaultHttp2RemoteFlowController.access$202(this.this$0, i);
        DefaultHttp2RemoteFlowController.access$1100(this.this$0).forEachActiveStream(new DefaultHttp2RemoteFlowController$WritabilityMonitor$1(this, iAccess$200));
        if (iAccess$200 <= 0 || !DefaultHttp2RemoteFlowController.access$1200(this.this$0)) {
            return;
        }
        writePendingBytes();
    }

    public final boolean isWritable(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) {
        return isWritableConnection() && defaultHttp2RemoteFlowController$FlowState.isWritable();
    }

    public final boolean isWritableConnection() {
        return ((long) DefaultHttp2RemoteFlowController.access$800(this.this$0).windowSize()) - this.totalPendingBytes > 0 && DefaultHttp2RemoteFlowController.access$1200(this.this$0);
    }

    public void windowSize(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState, int i) {
        defaultHttp2RemoteFlowController$FlowState.windowSize(i);
    }

    @Override // io.netty.handler.codec.http2.StreamByteDistributor$Writer
    public final void write(Http2Stream http2Stream, int i) {
        DefaultHttp2RemoteFlowController.access$100(this.this$0, http2Stream).writeAllocatedBytes(i);
    }

    public final void writePendingBytes() throws Http2Exception {
        if (this.inWritePendingBytes) {
            return;
        }
        this.inWritePendingBytes = true;
        try {
            int iAccess$900 = DefaultHttp2RemoteFlowController.access$900(this.this$0);
            while (DefaultHttp2RemoteFlowController.access$600(this.this$0).distribute(iAccess$900, this) && (iAccess$900 = DefaultHttp2RemoteFlowController.access$900(this.this$0)) > 0 && DefaultHttp2RemoteFlowController.access$1000(this.this$0)) {
            }
        } finally {
            this.inWritePendingBytes = false;
        }
    }

    public /* synthetic */ DefaultHttp2RemoteFlowController$WritabilityMonitor(DefaultHttp2RemoteFlowController defaultHttp2RemoteFlowController, DefaultHttp2RemoteFlowController$1 defaultHttp2RemoteFlowController$1) {
        this(defaultHttp2RemoteFlowController);
    }

    public void channelWritabilityChange() throws Http2Exception {
    }

    public void stateCancelled(DefaultHttp2RemoteFlowController$FlowState defaultHttp2RemoteFlowController$FlowState) {
    }
}
