package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerHandshaker$1 implements ChannelFutureListener {
    final /* synthetic */ WebSocketServerHandshaker this$0;
    final /* synthetic */ String val$encoderName;
    final /* synthetic */ ChannelPromise val$promise;

    public WebSocketServerHandshaker$1(WebSocketServerHandshaker webSocketServerHandshaker, String str, ChannelPromise channelPromise) {
        this.this$0 = webSocketServerHandshaker;
        this.val$encoderName = str;
        this.val$promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (!channelFuture.isSuccess()) {
            this.val$promise.setFailure(channelFuture.cause());
        } else {
            channelFuture.channel().pipeline().remove(this.val$encoderName);
            this.val$promise.setSuccess();
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
