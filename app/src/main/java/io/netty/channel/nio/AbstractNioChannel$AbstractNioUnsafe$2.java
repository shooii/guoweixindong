package io.netty.channel.nio;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractNioChannel$AbstractNioUnsafe$2 implements ChannelFutureListener {
    final /* synthetic */ AbstractNioChannel$AbstractNioUnsafe this$1;

    public AbstractNioChannel$AbstractNioUnsafe$2(AbstractNioChannel$AbstractNioUnsafe abstractNioChannel$AbstractNioUnsafe) {
        this.this$1 = abstractNioChannel$AbstractNioUnsafe;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isCancelled()) {
            if (AbstractNioChannel.access$400(this.this$1.this$0) != null) {
                AbstractNioChannel.access$400(this.this$1.this$0).cancel(false);
            }
            AbstractNioChannel.access$202(this.this$1.this$0, null);
            AbstractNioChannel$AbstractNioUnsafe abstractNioChannel$AbstractNioUnsafe = this.this$1;
            abstractNioChannel$AbstractNioUnsafe.close(abstractNioChannel$AbstractNioUnsafe.voidPromise());
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
