package io.netty.handler.codec.http.websocketx;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class WebSocketProtocolHandler$3 implements ChannelFutureListener {
    final /* synthetic */ WebSocketProtocolHandler this$0;
    final /* synthetic */ Future val$timeoutTask;

    public WebSocketProtocolHandler$3(WebSocketProtocolHandler webSocketProtocolHandler, Future future) {
        this.this$0 = webSocketProtocolHandler;
        this.val$timeoutTask = future;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        this.val$timeoutTask.cancel(false);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
