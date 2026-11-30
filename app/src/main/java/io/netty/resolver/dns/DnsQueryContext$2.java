package io.netty.resolver.dns;

import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.dns.DnsQuery;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsQueryContext$2 implements GenericFutureListener<Future<? super Channel>> {
    final /* synthetic */ DnsQueryContext this$0;
    final /* synthetic */ DnsQuery val$query;
    final /* synthetic */ ChannelPromise val$writePromise;

    public DnsQueryContext$2(DnsQueryContext dnsQueryContext, DnsQuery dnsQuery, ChannelPromise channelPromise) {
        this.this$0 = dnsQueryContext;
        this.val$query = dnsQuery;
        this.val$writePromise = channelPromise;
    }

    @Override // io.netty.util.concurrent.GenericFutureListener
    public void operationComplete(Future<? super Channel> future) {
        if (future.isSuccess()) {
            DnsQueryContext.access$000(this.this$0, this.val$query, true, this.val$writePromise);
        } else {
            DnsQueryContext.access$100(this.this$0, this.val$query, future.cause(), this.val$writePromise);
        }
    }
}
