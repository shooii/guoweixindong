package io.netty.channel.pool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class FixedChannelPool$TimeoutTask implements Runnable {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    final /* synthetic */ FixedChannelPool this$0;

    private FixedChannelPool$TimeoutTask(FixedChannelPool fixedChannelPool) {
        this.this$0 = fixedChannelPool;
    }

    public abstract void onTimeout(FixedChannelPool$AcquireTask fixedChannelPool$AcquireTask);

    @Override // java.lang.Runnable
    public final void run() {
        long jNanoTime = System.nanoTime();
        while (true) {
            FixedChannelPool$AcquireTask fixedChannelPool$AcquireTask = (FixedChannelPool$AcquireTask) FixedChannelPool.access$800(this.this$0).peek();
            if (fixedChannelPool$AcquireTask == null || jNanoTime - fixedChannelPool$AcquireTask.expireNanoTime < 0) {
                return;
            }
            FixedChannelPool.access$800(this.this$0).remove();
            FixedChannelPool.access$906(this.this$0);
            onTimeout(fixedChannelPool$AcquireTask);
        }
    }

    public /* synthetic */ FixedChannelPool$TimeoutTask(FixedChannelPool fixedChannelPool, FixedChannelPool$1 fixedChannelPool$1) {
        this(fixedChannelPool);
    }
}
