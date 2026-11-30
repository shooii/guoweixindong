package io.netty.handler.ssl;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$10 implements ChannelFutureListener {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ChannelPromise val$promise;
    final /* synthetic */ Future val$timeoutFuture;

    public SslHandler$10(SslHandler sslHandler, Future future, ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        this.this$0 = sslHandler;
        this.val$timeoutFuture = future;
        this.val$ctx = channelHandlerContext;
        this.val$promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Future future = this.val$timeoutFuture;
        if (future != null) {
            future.cancel(false);
        }
        long jAccess$2600 = SslHandler.access$2600(this.this$0);
        if (jAccess$2600 > 0) {
            SslHandler.access$2700(this.this$0).addListener((GenericFutureListener) new SslHandler$10$2(this, !SslHandler.access$2700(this.this$0).isDone() ? this.val$ctx.executor().schedule((Runnable) new SslHandler$10$1(this, jAccess$2600), jAccess$2600, TimeUnit.MILLISECONDS) : null));
        } else {
            ChannelHandlerContext channelHandlerContext = this.val$ctx;
            SslHandler.access$2500(channelHandlerContext.close(channelHandlerContext.newPromise()), this.val$promise);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
