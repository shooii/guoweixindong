package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientProtocolHandshakeHandler$1 implements ChannelFutureListener {
    final /* synthetic */ WebSocketClientProtocolHandshakeHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;

    public WebSocketClientProtocolHandshakeHandler$1(WebSocketClientProtocolHandshakeHandler webSocketClientProtocolHandshakeHandler, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = webSocketClientProtocolHandshakeHandler;
        this.val$ctx = channelHandlerContext;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            this.val$ctx.fireUserEventTriggered(WebSocketClientProtocolHandler$ClientHandshakeStateEvent.HANDSHAKE_ISSUED);
        } else {
            WebSocketClientProtocolHandshakeHandler.access$000(this.this$0).tryFailure(channelFuture.cause());
            this.val$ctx.fireExceptionCaught(channelFuture.cause());
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
