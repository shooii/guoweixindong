package io.netty.handler.proxy;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ProxyHandler$1 implements ChannelFutureListener {
    final /* synthetic */ ProxyHandler this$0;

    public ProxyHandler$1(ProxyHandler proxyHandler) {
        this.this$0 = proxyHandler;
    }

    public void operationComplete(ChannelFuture channelFuture) throws Exception {
        if (channelFuture.isSuccess()) {
            return;
        }
        ProxyHandler.access$100(this.this$0, channelFuture.cause());
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
