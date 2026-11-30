package io.netty.channel;

import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VoidChannelPromise$1 implements ChannelFutureListener {
    final /* synthetic */ VoidChannelPromise this$0;

    public VoidChannelPromise$1(VoidChannelPromise voidChannelPromise) {
        this.this$0 = voidChannelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        Throwable thCause = channelFuture.cause();
        if (thCause != null) {
            VoidChannelPromise.access$000(this.this$0, thCause);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
