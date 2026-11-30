package io.netty.channel.epoll;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollStreamChannel$7 implements ChannelFutureListener {
    final /* synthetic */ AbstractEpollStreamChannel this$0;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ ChannelFuture val$shutdownOutputFuture;

    public AbstractEpollStreamChannel$7(AbstractEpollStreamChannel abstractEpollStreamChannel, ChannelFuture channelFuture, ChannelPromise channelPromise) {
        this.this$0 = abstractEpollStreamChannel;
        this.val$shutdownOutputFuture = channelFuture;
        this.val$promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        AbstractEpollStreamChannel.access$300(this.val$shutdownOutputFuture, channelFuture, this.val$promise);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
