package io.netty.handler.ssl;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$2 implements ChannelFutureListener {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public SslHandler$2(SslHandler sslHandler, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = sslHandler;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Throwable thCause = channelFuture.cause();
        if (thCause != null) {
            SslHandler.access$600(this.this$0, this.val$ctx, thCause);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
