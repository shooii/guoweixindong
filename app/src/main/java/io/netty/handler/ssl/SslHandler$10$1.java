package io.netty.handler.ssl;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$10$1 implements Runnable {
    final /* synthetic */ SslHandler$10 this$1;
    final /* synthetic */ long val$closeNotifyReadTimeout;

    public SslHandler$10$1(SslHandler$10 sslHandler$10, long j) {
        this.this$1 = sslHandler$10;
        this.val$closeNotifyReadTimeout = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (SslHandler.access$2700(this.this$1.this$0).isDone()) {
            return;
        }
        SslHandler.access$2400().debug("{} did not receive close_notify in {}ms; force-closing the connection.", this.this$1.val$ctx.channel(), Long.valueOf(this.val$closeNotifyReadTimeout));
        ChannelHandlerContext channelHandlerContext = this.this$1.val$ctx;
        SslHandler.access$2500(channelHandlerContext.close(channelHandlerContext.newPromise()), this.this$1.val$promise);
    }
}
