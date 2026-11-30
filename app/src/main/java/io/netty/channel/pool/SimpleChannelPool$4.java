package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimpleChannelPool$4 implements FutureListener<Boolean> {
    final /* synthetic */ SimpleChannelPool this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ Promise val$promise;

    public SimpleChannelPool$4(SimpleChannelPool simpleChannelPool, Channel channel, Promise promise) {
        this.this$0 = simpleChannelPool;
        this.val$channel = channel;
        this.val$promise = promise;
    }

    public void operationComplete(Future<Boolean> future) {
        SimpleChannelPool.access$200(this.this$0, future, this.val$channel, this.val$promise);
    }
}
