package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpRequest;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerProtocolHandshakeHandler$1 implements ChannelFutureListener {
    final /* synthetic */ WebSocketServerProtocolHandshakeHandler this$0;
    final /* synthetic */ ChannelHandlerContext val$ctx;
    final /* synthetic */ WebSocketServerHandshaker val$handshaker;
    final /* synthetic */ ChannelPromise val$localHandshakePromise;
    final /* synthetic */ HttpRequest val$req;

    public WebSocketServerProtocolHandshakeHandler$1(WebSocketServerProtocolHandshakeHandler webSocketServerProtocolHandshakeHandler, ChannelPromise channelPromise, ChannelHandlerContext channelHandlerContext, HttpRequest httpRequest, WebSocketServerHandshaker webSocketServerHandshaker) {
        this.this$0 = webSocketServerProtocolHandshakeHandler;
        this.val$localHandshakePromise = channelPromise;
        this.val$ctx = channelHandlerContext;
        this.val$req = httpRequest;
        this.val$handshaker = webSocketServerHandshaker;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        boolean zIsSuccess = channelFuture.isSuccess();
        ChannelPromise channelPromise = this.val$localHandshakePromise;
        if (!zIsSuccess) {
            channelPromise.tryFailure(channelFuture.cause());
            this.val$ctx.fireExceptionCaught(channelFuture.cause());
        } else {
            channelPromise.trySuccess();
            this.val$ctx.fireUserEventTriggered(WebSocketServerProtocolHandler$ServerHandshakeStateEvent.HANDSHAKE_COMPLETE);
            this.val$ctx.fireUserEventTriggered(new WebSocketServerProtocolHandler$HandshakeComplete(this.val$req.uri(), this.val$req.headers(), this.val$handshaker.selectedSubprotocol()));
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
