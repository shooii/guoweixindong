package io.netty.handler.proxy;

import io.netty.channel.Channel;
import io.netty.util.concurrent.DefaultPromise;
import io.netty.util.concurrent.EventExecutor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ProxyHandler$LazyChannelPromise extends DefaultPromise<Channel> {
    final /* synthetic */ ProxyHandler this$0;

    private ProxyHandler$LazyChannelPromise(ProxyHandler proxyHandler) {
        this.this$0 = proxyHandler;
    }

    @Override // io.netty.util.concurrent.DefaultPromise
    public EventExecutor executor() {
        if (ProxyHandler.access$300(this.this$0) != null) {
            return ProxyHandler.access$300(this.this$0).executor();
        }
        mq5.a();
        return null;
    }

    public /* synthetic */ ProxyHandler$LazyChannelPromise(ProxyHandler proxyHandler, ProxyHandler$1 proxyHandler$1) {
        this(proxyHandler);
    }
}
