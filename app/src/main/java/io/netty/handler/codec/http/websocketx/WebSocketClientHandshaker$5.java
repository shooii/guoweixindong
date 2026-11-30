package io.netty.handler.codec.http.websocketx;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelOutboundInvoker;
import io.netty.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$5 implements ChannelFutureListener {
    final /* synthetic */ WebSocketClientHandshaker this$0;
    final /* synthetic */ Channel val$channel;
    final /* synthetic */ long val$forceCloseTimeoutMillis;
    final /* synthetic */ WebSocketClientHandshaker val$handshaker;
    final /* synthetic */ ChannelOutboundInvoker val$invoker;

    public WebSocketClientHandshaker$5(WebSocketClientHandshaker webSocketClientHandshaker, Channel channel, WebSocketClientHandshaker webSocketClientHandshaker2, ChannelOutboundInvoker channelOutboundInvoker, long j) {
        this.this$0 = webSocketClientHandshaker;
        this.val$channel = channel;
        this.val$handshaker = webSocketClientHandshaker2;
        this.val$invoker = channelOutboundInvoker;
        this.val$forceCloseTimeoutMillis = j;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (channelFuture.isSuccess() && this.val$channel.isActive() && WebSocketClientHandshaker.access$000().compareAndSet(this.val$handshaker, 0, 1)) {
            this.val$channel.closeFuture().addListener(new WebSocketClientHandshaker$5$2(this, this.val$channel.eventLoop().schedule(new WebSocketClientHandshaker$5$1(this), this.val$forceCloseTimeoutMillis, TimeUnit.MILLISECONDS)));
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
