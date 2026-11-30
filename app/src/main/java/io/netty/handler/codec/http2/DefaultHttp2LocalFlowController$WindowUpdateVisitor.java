package io.netty.handler.codec.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultHttp2LocalFlowController$WindowUpdateVisitor implements Http2StreamVisitor {
    private Http2Exception$CompositeStreamException compositeException;
    private final int delta;
    final /* synthetic */ DefaultHttp2LocalFlowController this$0;

    public DefaultHttp2LocalFlowController$WindowUpdateVisitor(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController, int i) {
        this.this$0 = defaultHttp2LocalFlowController;
        this.delta = i;
    }

    public void throwIfError() throws Http2Exception$CompositeStreamException {
        Http2Exception$CompositeStreamException http2Exception$CompositeStreamException = this.compositeException;
        if (http2Exception$CompositeStreamException != null) {
            throw http2Exception$CompositeStreamException;
        }
    }

    @Override // io.netty.handler.codec.http2.Http2StreamVisitor
    public boolean visit(Http2Stream http2Stream) throws Http2Exception {
        try {
            DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateAccess$300 = DefaultHttp2LocalFlowController.access$300(this.this$0, http2Stream);
            defaultHttp2LocalFlowController$FlowStateAccess$300.incrementFlowControlWindows(this.delta);
            defaultHttp2LocalFlowController$FlowStateAccess$300.incrementInitialStreamWindow(this.delta);
            return true;
        } catch (Http2Exception$StreamException e) {
            Http2Exception$CompositeStreamException http2Exception$CompositeStreamException = this.compositeException;
            if (http2Exception$CompositeStreamException == null) {
                http2Exception$CompositeStreamException = new Http2Exception$CompositeStreamException(e.error(), 4);
                this.compositeException = http2Exception$CompositeStreamException;
            }
            http2Exception$CompositeStreamException.add(e);
            return true;
        }
    }
}
