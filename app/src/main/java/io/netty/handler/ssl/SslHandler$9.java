package io.netty.handler.ssl;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$9 implements Runnable {
    final /* synthetic */ SslHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ ChannelFuture val$flushFuture;
    final /* synthetic */ ChannelPromise val$promise;

    public SslHandler$9(SslHandler sslHandler, ChannelFuture channelFuture, ChannelHandlerContext channelHandlerContext, ChannelPromise channelPromise) {
        this.this$0 = sslHandler;
        this.val$flushFuture = channelFuture;
        this.val$ctx = channelHandlerContext;
        this.val$promise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$flushFuture.isDone()) {
            return;
        }
        SslHandler.access$2400().warn("{} Last write attempt timed out; force-closing the connection.", this.val$ctx.channel());
        ChannelHandlerContext channelHandlerContext = this.val$ctx;
        SslHandler.access$2500(channelHandlerContext.close(channelHandlerContext.newPromise()), this.val$promise);
    }
}
