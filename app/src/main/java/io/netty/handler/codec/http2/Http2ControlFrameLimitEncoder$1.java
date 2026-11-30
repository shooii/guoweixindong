package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2ControlFrameLimitEncoder$1 implements ChannelFutureListener {
    final /* synthetic */ Http2ControlFrameLimitEncoder this$0;

    public Http2ControlFrameLimitEncoder$1(Http2ControlFrameLimitEncoder http2ControlFrameLimitEncoder) {
        this.this$0 = http2ControlFrameLimitEncoder;
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Http2ControlFrameLimitEncoder.access$010(this.this$0);
    }
}
