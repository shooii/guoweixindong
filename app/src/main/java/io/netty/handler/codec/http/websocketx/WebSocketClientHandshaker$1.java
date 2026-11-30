package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpClientCodec;
import io.netty.handler.codec.http.HttpRequestEncoder;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$1 implements ChannelFutureListener {
    final /* synthetic */ WebSocketClientHandshaker this$0;
    final /* synthetic */ ChannelPromise val$promise;

    public WebSocketClientHandshaker$1(WebSocketClientHandshaker webSocketClientHandshaker, ChannelPromise channelPromise) {
        this.this$0 = webSocketClientHandshaker;
        this.val$promise = channelPromise;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        if (!channelFuture.isSuccess()) {
            this.val$promise.setFailure(channelFuture.cause());
            return;
        }
        ChannelPipeline channelPipelinePipeline = channelFuture.channel().pipeline();
        ChannelHandlerContext channelHandlerContextContext = channelPipelinePipeline.context(HttpRequestEncoder.class);
        if (channelHandlerContextContext == null) {
            channelHandlerContextContext = channelPipelinePipeline.context(HttpClientCodec.class);
        }
        if (channelHandlerContextContext == null) {
            this.val$promise.setFailure(new IllegalStateException("ChannelPipeline does not contain an HttpRequestEncoder or HttpClientCodec"));
        } else {
            channelPipelinePipeline.addAfter(channelHandlerContextContext.name(), "ws-encoder", this.this$0.newWebSocketEncoder());
            this.val$promise.setSuccess();
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
