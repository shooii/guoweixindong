package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$4 implements FutureListener<Void> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ FixedChannelPool this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ Promise val$promise;

    public FixedChannelPool$4(FixedChannelPool fixedChannelPool, Channel channel, Promise promise) {
        this.this$0 = fixedChannelPool;
        this.val$channel = channel;
        this.val$promise = promise;
    }

    public void operationComplete(Future<Void> future) {
        try {
            if (FixedChannelPool.access$500(this.this$0)) {
                this.val$channel.close();
                this.val$promise.setFailure(new IllegalStateException("FixedChannelPool was closed"));
            } else if (future.isSuccess()) {
                FixedChannelPool.access$600(this.this$0);
                this.val$promise.setSuccess((Object) null);
            } else {
                if (!(future.cause() instanceof IllegalArgumentException)) {
                    FixedChannelPool.access$600(this.this$0);
                }
                this.val$promise.setFailure(future.cause());
            }
        } catch (Throwable th) {
            this.val$promise.tryFailure(th);
        }
    }
}
