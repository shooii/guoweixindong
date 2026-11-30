package io.netty.resolver.dns;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsQueryContext$3 implements ChannelFutureListener {
    final /* synthetic */ DnsQueryContext this$0;
    final /* synthetic */ ChannelFuture val$writeFuture;

    public DnsQueryContext$3(DnsQueryContext dnsQueryContext, ChannelFuture channelFuture) {
        this.this$0 = dnsQueryContext;
        this.val$writeFuture = channelFuture;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        DnsQueryContext.access$200(this.this$0, this.val$writeFuture);
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
