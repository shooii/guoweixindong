package io.netty.handler.codec.http.websocketx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketProtocolHandler$2 implements Runnable {
    final /* synthetic */ WebSocketProtocolHandler this$0;

    public WebSocketProtocolHandler$2(WebSocketProtocolHandler webSocketProtocolHandler) {
        this.this$0 = webSocketProtocolHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (WebSocketProtocolHandler.access$000(this.this$0).isDone()) {
            return;
        }
        WebSocketProtocolHandler.access$000(this.this$0).tryFailure(this.this$0.buildHandshakeException("send close frame timed out"));
    }
}
