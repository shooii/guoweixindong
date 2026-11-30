package io.netty.handler.codec.http2;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Http2FrameCodec$4 implements ChannelFutureListener {
    final /* synthetic */ Http2FrameCodec this$0;
    final /* synthetic */ int val$streamId;

    public Http2FrameCodec$4(Http2FrameCodec http2FrameCodec, int i) {
        this.this$0 = http2FrameCodec;
        this.val$streamId = i;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Http2FrameCodec.access$310(this.this$0);
        Http2FrameCodec.access$400(this.this$0, channelFuture, this.val$streamId);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
