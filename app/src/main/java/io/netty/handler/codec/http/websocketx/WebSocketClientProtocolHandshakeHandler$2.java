package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientProtocolHandshakeHandler$2 implements Runnable {
    final /* synthetic */ WebSocketClientProtocolHandshakeHandler this$0;
    final /* synthetic */ ChannelPromise val$localHandshakePromise;

    public WebSocketClientProtocolHandshakeHandler$2(WebSocketClientProtocolHandshakeHandler webSocketClientProtocolHandshakeHandler, ChannelPromise channelPromise) {
        this.this$0 = webSocketClientProtocolHandshakeHandler;
        this.val$localHandshakePromise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.val$localHandshakePromise.isDone() && this.val$localHandshakePromise.tryFailure(new WebSocketClientHandshakeException("handshake timed out"))) {
            WebSocketClientProtocolHandshakeHandler.access$100(this.this$0).flush().fireUserEventTriggered(WebSocketClientProtocolHandler$ClientHandshakeStateEvent.HANDSHAKE_TIMEOUT).close();
        }
    }
}
