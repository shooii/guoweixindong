package io.netty.channel.pool;

import io.netty.channel.Channel;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;
import io.netty.util.concurrent.Promise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$AcquireListener implements FutureListener<Channel> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    protected boolean acquired;
    private final Promise<Channel> originalPromise;
    final /* synthetic */ FixedChannelPool this$0;

    public FixedChannelPool$AcquireListener(FixedChannelPool fixedChannelPool, Promise<Channel> promise) {
        this.this$0 = fixedChannelPool;
        this.originalPromise = promise;
    }

    public void acquired() {
        if (this.acquired) {
            return;
        }
        FixedChannelPool.access$1100(this.this$0).incrementAndGet();
        this.acquired = true;
    }

    public void operationComplete(Future<Channel> future) throws Exception {
        try {
            if (FixedChannelPool.access$500(this.this$0)) {
                if (future.isSuccess()) {
                    future.getNow().close();
                }
                this.originalPromise.setFailure(new IllegalStateException("FixedChannelPool was closed"));
            } else {
                if (future.isSuccess()) {
                    this.originalPromise.setSuccess(future.getNow());
                    return;
                }
                boolean z = this.acquired;
                FixedChannelPool fixedChannelPool = this.this$0;
                if (z) {
                    FixedChannelPool.access$600(fixedChannelPool);
                } else {
                    FixedChannelPool.access$1000(fixedChannelPool);
                }
                this.originalPromise.setFailure(future.cause());
            }
        } catch (Throwable th) {
            this.originalPromise.tryFailure(th);
        }
    }
}
