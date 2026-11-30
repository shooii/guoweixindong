package io.netty.channel;

import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractChannel$AbstractUnsafe$4 implements ChannelFutureListener {
    final /* synthetic */ AbstractChannel$AbstractUnsafe this$1;
    final /* synthetic */ ChannelPromise val$promise;

    public AbstractChannel$AbstractUnsafe$4(AbstractChannel$AbstractUnsafe abstractChannel$AbstractUnsafe, ChannelPromise channelPromise) {
        this.this$1 = abstractChannel$AbstractUnsafe;
        this.val$promise = channelPromise;
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        this.val$promise.setSuccess();
    }
}
