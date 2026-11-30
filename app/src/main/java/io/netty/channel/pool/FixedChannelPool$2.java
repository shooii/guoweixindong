package io.netty.channel.pool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$2 extends FixedChannelPool$TimeoutTask {
    final /* synthetic */ FixedChannelPool this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedChannelPool$2(FixedChannelPool fixedChannelPool) {
        super(fixedChannelPool, null);
        this.this$0 = fixedChannelPool;
    }

    @Override // io.netty.channel.pool.FixedChannelPool$TimeoutTask
    public void onTimeout(FixedChannelPool$AcquireTask fixedChannelPool$AcquireTask) {
        fixedChannelPool$AcquireTask.acquired();
        FixedChannelPool.access$201(this.this$0, fixedChannelPool$AcquireTask.promise);
    }
}
