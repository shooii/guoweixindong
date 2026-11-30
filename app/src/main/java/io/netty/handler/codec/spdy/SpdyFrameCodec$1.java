package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SpdyFrameCodec$1 implements ChannelFutureListener {
    final /* synthetic */ SpdyFrameCodec this$0;

    public SpdyFrameCodec$1(SpdyFrameCodec spdyFrameCodec) {
        this.this$0 = spdyFrameCodec;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        SpdyFrameCodec.access$000(this.this$0).end();
        SpdyFrameCodec.access$100(this.this$0).end();
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
