package io.netty.handler.codec.http;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpObjectAggregator$2 implements ChannelFutureListener {
    final /* synthetic */ HttpObjectAggregator this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public HttpObjectAggregator$2(HttpObjectAggregator httpObjectAggregator, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = httpObjectAggregator;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        HttpObjectAggregator.access$000().debug("Failed to send a 413 Request Entity Too Large.", channelFuture.cause());
        this.val$ctx.close();
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
