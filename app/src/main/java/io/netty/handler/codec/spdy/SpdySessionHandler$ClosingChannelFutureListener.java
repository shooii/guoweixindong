package io.netty.handler.codec.spdy;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SpdySessionHandler$ClosingChannelFutureListener implements ChannelFutureListener {
    private final ChannelHandlerContext ctx;
    private final ChannelPromise promise;

    public SpdySessionHandler$ClosingChannelFutureListener(ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        this.ctx = channelHandlerContext;
        this.promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        this.ctx.close(this.promise);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
