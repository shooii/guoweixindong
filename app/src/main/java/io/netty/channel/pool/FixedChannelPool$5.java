package io.netty.channel.pool;

import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$5 implements Runnable {
    final /* synthetic */ FixedChannelPool this$0;
    final /* synthetic */ Promise val$closeComplete;

    public FixedChannelPool$5(FixedChannelPool fixedChannelPool, Promise promise) {
        this.this$0 = fixedChannelPool;
        this.val$closeComplete = promise;
    }

    @Override // java.lang.Runnable
    public void run() {
        FixedChannelPool.access$1200(this.this$0).addListener(new FixedChannelPool$5$1(this));
    }
}
