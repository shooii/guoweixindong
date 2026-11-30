package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPipeline;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$3 implements Runnable {
    final /* synthetic */ WebSocketClientHandshaker this$0;
    final /* synthetic */ ChannelHandlerContext val$context;
    final /* synthetic */ ChannelPipeline val$p;

    public WebSocketClientHandshaker$3(WebSocketClientHandshaker webSocketClientHandshaker, ChannelPipeline channelPipeline, ChannelHandlerContext channelHandlerContext) {
        this.this$0 = webSocketClientHandshaker;
        this.val$p = channelPipeline;
        this.val$context = channelHandlerContext;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$p.remove(this.val$context.handler());
    }
}
