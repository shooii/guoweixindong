package io.netty.channel.pool;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimpleChannelPool$2 implements ChannelFutureListener {
    final /* synthetic */ SimpleChannelPool this$0;
    final /* synthetic */ Promise val$promise;

    public SimpleChannelPool$2(SimpleChannelPool simpleChannelPool, Promise promise) {
        this.this$0 = simpleChannelPool;
        this.val$promise = promise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        SimpleChannelPool.access$000(this.this$0, channelFuture, this.val$promise);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
