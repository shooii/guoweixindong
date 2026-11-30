package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelPromise;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerProtocolHandshakeHandler$2 implements Runnable {
    final /* synthetic */ WebSocketServerProtocolHandshakeHandler this$0;
    final /* synthetic */ ChannelPromise val$localHandshakePromise;

    public WebSocketServerProtocolHandshakeHandler$2(WebSocketServerProtocolHandshakeHandler webSocketServerProtocolHandshakeHandler, ChannelPromise channelPromise) {
        this.this$0 = webSocketServerProtocolHandshakeHandler;
        this.val$localHandshakePromise = channelPromise;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.val$localHandshakePromise.isDone() || !this.val$localHandshakePromise.tryFailure(new WebSocketServerHandshakeException("handshake timed out"))) {
            return;
        }
        WebSocketServerProtocolHandshakeHandler.access$000(this.this$0).flush().fireUserEventTriggered(WebSocketServerProtocolHandler$ServerHandshakeStateEvent.HANDSHAKE_TIMEOUT).close();
    }
}
