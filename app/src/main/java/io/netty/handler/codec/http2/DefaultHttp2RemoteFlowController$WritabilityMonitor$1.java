package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2RemoteFlowController$WritabilityMonitor$1 implements Http2StreamVisitor {
    final /* synthetic */ DefaultHttp2RemoteFlowController$WritabilityMonitor this$1;
    final /* synthetic */ int val$delta;

    public DefaultHttp2RemoteFlowController$WritabilityMonitor$1(DefaultHttp2RemoteFlowController$WritabilityMonitor defaultHttp2RemoteFlowController$WritabilityMonitor, int i) {
        this.this$1 = defaultHttp2RemoteFlowController$WritabilityMonitor;
        this.val$delta = i;
    }

    @Override // io.netty.handler.codec.http2.Http2StreamVisitor
    public boolean visit(Http2Stream http2Stream) throws Http2Exception {
        DefaultHttp2RemoteFlowController.access$100(this.this$1.this$0, http2Stream).incrementStreamWindow(this.val$delta);
        return true;
    }
}
