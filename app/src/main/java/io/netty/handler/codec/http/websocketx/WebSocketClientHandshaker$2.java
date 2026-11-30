package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelPipeline;
import io.netty.handler.codec.http.HttpClientCodec;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$2 implements Runnable {
    final /* synthetic */ WebSocketClientHandshaker this$0;
    final /* synthetic */ HttpClientCodec val$codec;
    final /* synthetic */ ChannelPipeline val$p;

    public WebSocketClientHandshaker$2(WebSocketClientHandshaker webSocketClientHandshaker, ChannelPipeline channelPipeline, HttpClientCodec httpClientCodec) {
        this.this$0 = webSocketClientHandshaker;
        this.val$p = channelPipeline;
        this.val$codec = httpClientCodec;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$p.remove((ChannelHandler) this.val$codec);
    }
}
