package io.netty.handler.codec;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MessageAggregator$1 implements ChannelFutureListener {
    final /* synthetic */ MessageAggregator this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public MessageAggregator$1(MessageAggregator messageAggregator, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = messageAggregator;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        this.val$ctx.fireExceptionCaught(channelFuture.cause());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
