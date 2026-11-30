package io.netty.channel.kqueue;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractKQueueChannel$AbstractKQueueUnsafe$3 implements ChannelFutureListener {
    final /* synthetic */ AbstractKQueueChannel$AbstractKQueueUnsafe this$1;

    public AbstractKQueueChannel$AbstractKQueueUnsafe$3(AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe) {
        this.this$1 = abstractKQueueChannel$AbstractKQueueUnsafe;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isCancelled()) {
            if (AbstractKQueueChannel.access$500(this.this$1.this$0) != null) {
                AbstractKQueueChannel.access$500(this.this$1.this$0).cancel(false);
            }
            AbstractKQueueChannel.access$002(this.this$1.this$0, (ChannelPromise) null);
            AbstractKQueueChannel$AbstractKQueueUnsafe abstractKQueueChannel$AbstractKQueueUnsafe = this.this$1;
            abstractKQueueChannel$AbstractKQueueUnsafe.close(abstractKQueueChannel$AbstractKQueueUnsafe.voidPromise());
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
