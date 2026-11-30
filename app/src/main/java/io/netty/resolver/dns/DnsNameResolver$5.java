package io.netty.resolver.dns;

import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsNameResolver$5 implements ChannelFutureListener {
    final /* synthetic */ DnsNameResolver this$0;
    final /* synthetic */ AuthoritativeDnsServerCache val$authoritativeDnsServerCache;
    final /* synthetic */ DnsCnameCache val$cnameCache;
    final /* synthetic */ DnsCache val$resolveCache;

    public DnsNameResolver$5(DnsNameResolver dnsNameResolver, DnsCache dnsCache, DnsCnameCache dnsCnameCache, AuthoritativeDnsServerCache authoritativeDnsServerCache) {
        this.this$0 = dnsNameResolver;
        this.val$resolveCache = dnsCache;
        this.val$cnameCache = dnsCnameCache;
        this.val$authoritativeDnsServerCache = authoritativeDnsServerCache;
    }

    public void operationComplete(ChannelFuture channelFuture) {
        this.val$resolveCache.clear();
        this.val$cnameCache.clear();
        this.val$authoritativeDnsServerCache.clear();
    }

    public /* bridge */ /* synthetic */ void operationComplete(Future future) throws Exception {
        operationComplete((ChannelFuture) future);
    }
}
