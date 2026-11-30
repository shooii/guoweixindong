package io.netty.channel.socket.oio;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class OioSocketChannel$4 implements ChannelFutureListener {
    final /* synthetic */ OioSocketChannel this$0;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ ChannelFuture val$shutdownOutputFuture;

    public OioSocketChannel$4(OioSocketChannel oioSocketChannel, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        this.this$0 = oioSocketChannel;
        this.val$shutdownOutputFuture = channelFuture;
        this.val$promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        OioSocketChannel.access$300(this.val$shutdownOutputFuture, channelFuture, this.val$promise);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
