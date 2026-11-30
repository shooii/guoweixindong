package io.netty.channel;

import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ThreadPerChannelEventLoop$1 implements ChannelFutureListener {
    final /* synthetic */ ThreadPerChannelEventLoop this$0;

    public ThreadPerChannelEventLoop$1(ThreadPerChannelEventLoop threadPerChannelEventLoop) {
        this.this$0 = threadPerChannelEventLoop;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        boolean zIsSuccess = channelFuture.isSuccess();
        ThreadPerChannelEventLoop threadPerChannelEventLoop = this.this$0;
        if (zIsSuccess) {
            ThreadPerChannelEventLoop.access$002(threadPerChannelEventLoop, channelFuture.channel());
        } else {
            threadPerChannelEventLoop.deregister();
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
