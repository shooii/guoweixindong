package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimpleChannelPool$3 implements Runnable {
    final /* synthetic */ SimpleChannelPool this$0;
    final /* synthetic */ Channel val$ch;
    final /* synthetic */ Promise val$promise;

    public SimpleChannelPool$3(SimpleChannelPool simpleChannelPool, Channel channel, Promise promise) {
        this.this$0 = simpleChannelPool;
        this.val$ch = channel;
        this.val$promise = promise;
    }

    @Override // java.lang.Runnable
    public void run() {
        SimpleChannelPool.access$100(this.this$0, this.val$ch, this.val$promise);
    }
}
