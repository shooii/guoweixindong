package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerExtensionHandler$2 implements ChannelFutureListener {
    final /* synthetic */ WebSocketServerExtensionHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public WebSocketServerExtensionHandler$2(WebSocketServerExtensionHandler webSocketServerExtensionHandler, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = webSocketServerExtensionHandler;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess()) {
            this.val$ctx.pipeline().remove((ChannelHandler) this.this$0);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
