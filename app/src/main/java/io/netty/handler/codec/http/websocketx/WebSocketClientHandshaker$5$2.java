package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$5$2 implements ChannelFutureListener {
    final /* synthetic */ WebSocketClientHandshaker$5 this$1;
    final /* synthetic */ Future val$forceCloseFuture;

    public WebSocketClientHandshaker$5$2(WebSocketClientHandshaker$5 webSocketClientHandshaker$5, Future future) {
        this.this$1 = webSocketClientHandshaker$5;
        this.val$forceCloseFuture = future;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        this.val$forceCloseFuture.cancel(false);
    }

    public /* bridge */ /* synthetic */ void operationComplete(io.netty.util.concurrent.Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
