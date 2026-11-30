package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Promise;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class FixedChannelPool$AcquireTask extends FixedChannelPool$AcquireListener {
    final long expireNanoTime;
    final Promise<Channel> promise;
    final /* synthetic */ FixedChannelPool this$0;
    ScheduledFuture<?> timeoutFuture;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedChannelPool$AcquireTask(FixedChannelPool fixedChannelPool, Promise<Channel> promise) {
        super(fixedChannelPool, promise);
        this.this$0 = fixedChannelPool;
        this.expireNanoTime = System.nanoTime() + FixedChannelPool.access$700(fixedChannelPool);
        this.promise = FixedChannelPool.access$400(fixedChannelPool).newPromise().addListener(this);
    }
}
