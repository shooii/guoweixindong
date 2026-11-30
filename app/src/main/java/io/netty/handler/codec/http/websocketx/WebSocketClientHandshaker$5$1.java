package io.netty.handler.codec.http.websocketx;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketClientHandshaker$5$1 implements Runnable {
    final /* synthetic */ WebSocketClientHandshaker$5 this$1;

    public WebSocketClientHandshaker$5$1(WebSocketClientHandshaker$5 webSocketClientHandshaker$5) {
        this.this$1 = webSocketClientHandshaker$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.this$1.val$channel.isActive()) {
            this.this$1.val$invoker.close();
            WebSocketClientHandshaker.access$102(this.this$1.this$0, true);
        }
    }
}
