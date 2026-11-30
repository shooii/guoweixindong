package io.netty.resolver.dns;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$4 implements ChannelFutureListener {
    final /* synthetic */ DnsNameResolver this$0;

    public DnsNameResolver$4(DnsNameResolver dnsNameResolver) {
        this.this$0 = dnsNameResolver;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        Throwable thCause = channelFuture.cause();
        if (thCause != null) {
            this.this$0.channelReadyPromise.tryFailure(thCause);
        }
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
