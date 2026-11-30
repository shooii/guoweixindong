package io.netty.handler.ssl;

import io.netty.channel.ChannelHandlerContext;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AbstractSniHandler$1 implements Runnable {
    final /* synthetic */ AbstractSniHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public AbstractSniHandler$1(AbstractSniHandler abstractSniHandler, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = abstractSniHandler;
        this.val$ctx = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$ctx.channel().isActive()) {
            this.val$ctx.fireUserEventTriggered(new SniCompletionEvent(new SslHandshakeTimeoutException("handshake timed out after " + this.this$0.handshakeTimeoutMillis + "ms")));
            this.val$ctx.close();
        }
    }
}
