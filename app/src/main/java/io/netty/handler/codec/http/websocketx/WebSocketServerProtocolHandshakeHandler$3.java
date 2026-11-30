package io.netty.handler.codec.http.websocketx;

import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.FutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketServerProtocolHandshakeHandler$3 implements FutureListener<Void> {
    final /* synthetic */ WebSocketServerProtocolHandshakeHandler this$0;
    final /* synthetic */ Future val$timeoutFuture;

    public WebSocketServerProtocolHandshakeHandler$3(WebSocketServerProtocolHandshakeHandler webSocketServerProtocolHandshakeHandler, Future future) {
        this.this$0 = webSocketServerProtocolHandshakeHandler;
        this.val$timeoutFuture = future;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<Void> future) {
        this.val$timeoutFuture.cancel(false);
    }
}
