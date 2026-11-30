package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultAuthoritativeDnsServerCache$1 extends Cache<InetSocketAddress> {
    final /* synthetic */ DefaultAuthoritativeDnsServerCache this$0;

    public DefaultAuthoritativeDnsServerCache$1(DefaultAuthoritativeDnsServerCache defaultAuthoritativeDnsServerCache) {
        this.this$0 = defaultAuthoritativeDnsServerCache;
    }

    /* JADX INFO: renamed from: equals, reason: avoid collision after fix types in other method */
    public boolean equals2(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        return PlatformDependent.javaVersion() >= 7 ? inetSocketAddress.getHostString().equalsIgnoreCase(inetSocketAddress2.getHostString()) : inetSocketAddress.getHostName().equalsIgnoreCase(inetSocketAddress2.getHostName());
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean shouldReplaceAll(InetSocketAddress inetSocketAddress) {
        return shouldReplaceAll2(inetSocketAddress);
    }

    @Override // io.netty.resolver.dns.Cache
    public void sortEntries(String str, List<InetSocketAddress> list) {
        if (DefaultAuthoritativeDnsServerCache.access$000(this.this$0) != null) {
            Collections.sort(list, DefaultAuthoritativeDnsServerCache.access$000(this.this$0));
        }
    }

    /* JADX INFO: renamed from: shouldReplaceAll, reason: avoid collision after fix types in other method */
    public boolean shouldReplaceAll2(InetSocketAddress inetSocketAddress) {
        return false;
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean equals(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2) {
        return equals2(inetSocketAddress, inetSocketAddress2);
    }
}
