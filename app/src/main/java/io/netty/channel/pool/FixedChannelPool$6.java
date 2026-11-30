package io.netty.channel.pool;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class FixedChannelPool$6 implements Callable<Void> {
    final /* synthetic */ FixedChannelPool this$0;

    public FixedChannelPool$6(FixedChannelPool fixedChannelPool) {
        this.this$0 = fixedChannelPool;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() throws Exception {
        FixedChannelPool.access$1301(this.this$0);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
