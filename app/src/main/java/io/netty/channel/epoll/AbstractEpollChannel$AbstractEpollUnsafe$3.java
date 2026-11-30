package io.netty.channel.epoll;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AbstractEpollChannel$AbstractEpollUnsafe$3 implements ChannelFutureListener {
    final /* synthetic */ AbstractEpollChannel$AbstractEpollUnsafe this$1;

    public AbstractEpollChannel$AbstractEpollUnsafe$3(AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe) {
        this.this$1 = abstractEpollChannel$AbstractEpollUnsafe;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isCancelled()) {
            if (AbstractEpollChannel.access$300(this.this$1.this$0) != null) {
                AbstractEpollChannel.access$300(this.this$1.this$0).cancel(false);
            }
            AbstractEpollChannel.access$102(this.this$1.this$0, (ChannelPromise) null);
            AbstractEpollChannel$AbstractEpollUnsafe abstractEpollChannel$AbstractEpollUnsafe = this.this$1;
            abstractEpollChannel$AbstractEpollUnsafe.close(abstractEpollChannel$AbstractEpollUnsafe.voidPromise());
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
