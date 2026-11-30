package io.netty.handler.codec.http2;

import io.netty.util.internal.PlatformDependent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2LocalFlowController$1 extends Http2ConnectionAdapter {
    final /* synthetic */ DefaultHttp2LocalFlowController this$0;

    public DefaultHttp2LocalFlowController$1(DefaultHttp2LocalFlowController defaultHttp2LocalFlowController) {
        this.this$0 = defaultHttp2LocalFlowController;
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamActive(Http2Stream http2Stream) {
        Http2Connection$PropertyKey http2Connection$PropertyKeyAccess$000 = DefaultHttp2LocalFlowController.access$000(this.this$0);
        DefaultHttp2LocalFlowController defaultHttp2LocalFlowController = this.this$0;
        http2Stream.setProperty(http2Connection$PropertyKeyAccess$000, new DefaultHttp2LocalFlowController$DefaultState(defaultHttp2LocalFlowController, http2Stream, DefaultHttp2LocalFlowController.access$200(defaultHttp2LocalFlowController)));
    }

    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamAdded(Http2Stream http2Stream) {
        http2Stream.setProperty(DefaultHttp2LocalFlowController.access$000(this.this$0), DefaultHttp2LocalFlowController.access$100());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.netty.handler.codec.http2.Http2Connection$PropertyKey] */
    @Override // io.netty.handler.codec.http2.Http2ConnectionAdapter, io.netty.handler.codec.http2.Http2Connection$Listener
    public void onStreamClosed(Http2Stream http2Stream) {
        try {
            try {
                DefaultHttp2LocalFlowController$FlowState defaultHttp2LocalFlowController$FlowStateAccess$300 = DefaultHttp2LocalFlowController.access$300(this.this$0, http2Stream);
                int iUnconsumedBytes = defaultHttp2LocalFlowController$FlowStateAccess$300.unconsumedBytes();
                if (DefaultHttp2LocalFlowController.access$400(this.this$0) != null && iUnconsumedBytes > 0 && DefaultHttp2LocalFlowController.access$500(this.this$0, defaultHttp2LocalFlowController$FlowStateAccess$300, iUnconsumedBytes)) {
                    DefaultHttp2LocalFlowController.access$400(this.this$0).flush();
                }
            } catch (Http2Exception e) {
                PlatformDependent.throwException(e);
            }
        } finally {
            http2Stream.setProperty(DefaultHttp2LocalFlowController.access$000(this.this$0), DefaultHttp2LocalFlowController.access$100());
        }
    }
}
