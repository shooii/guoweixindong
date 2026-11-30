package okhttp3.internal.ws;

import java.io.IOException;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.connection.Exchange;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealWebSocket$connect$1 implements Callback {
    final /* synthetic */ Request $request;
    final /* synthetic */ RealWebSocket this$0;

    public RealWebSocket$connect$1(RealWebSocket realWebSocket, Request request) {
        this.this$0 = realWebSocket;
        this.$request = request;
    }

    @Override // okhttp3.Callback
    public void onFailure(Call call, IOException iOException) {
        call.getClass();
        iOException.getClass();
        this.this$0.failWebSocket(iOException, null);
    }

    @Override // okhttp3.Callback
    public void onResponse(Call call, Response response) throws IOException {
        call.getClass();
        response.getClass();
        Exchange exchange = response.exchange();
        try {
            this.this$0.checkUpgradeSuccess$okhttp(response, exchange);
            exchange.getClass();
            RealWebSocket$Streams realWebSocket$StreamsNewWebSocketStreams = exchange.newWebSocketStreams();
            WebSocketExtensions webSocketExtensions = WebSocketExtensions.Companion.parse(response.headers());
            RealWebSocket.access$setExtensions$p(this.this$0, webSocketExtensions);
            if (!RealWebSocket.access$isValid(this.this$0, webSocketExtensions)) {
                RealWebSocket realWebSocket = this.this$0;
                synchronized (realWebSocket) {
                    RealWebSocket.access$getMessageAndCloseQueue$p(realWebSocket).clear();
                    realWebSocket.close(1010, "unexpected Sec-WebSocket-Extensions in response header");
                }
            }
            try {
                this.this$0.initReaderAndWriter(Util.okHttpName + " WebSocket " + this.$request.url().redact(), realWebSocket$StreamsNewWebSocketStreams);
                this.this$0.getListener$okhttp().onOpen(this.this$0, response);
                this.this$0.loopReader();
            } catch (Exception e) {
                this.this$0.failWebSocket(e, null);
            }
        } catch (IOException e2) {
            this.this$0.failWebSocket(e2, response);
            Util.closeQuietly(response);
            if (exchange != null) {
                exchange.webSocketUpgradeFailed();
            }
        }
    }
}
