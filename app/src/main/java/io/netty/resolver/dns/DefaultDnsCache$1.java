package io.netty.resolver.dns;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultDnsCache$1 extends Cache<DefaultDnsCache$DefaultDnsCacheEntry> {
    final /* synthetic */ DefaultDnsCache this$0;

    public DefaultDnsCache$1(DefaultDnsCache defaultDnsCache) {
        this.this$0 = defaultDnsCache;
    }

    /* JADX INFO: renamed from: equals, reason: avoid collision after fix types in other method */
    public boolean equals2(DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry, DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry2) {
        if (defaultDnsCache$DefaultDnsCacheEntry.address() != null) {
            return defaultDnsCache$DefaultDnsCacheEntry.address().equals(defaultDnsCache$DefaultDnsCacheEntry2.address());
        }
        if (defaultDnsCache$DefaultDnsCacheEntry2.address() != null) {
            return false;
        }
        return defaultDnsCache$DefaultDnsCacheEntry.cause().equals(defaultDnsCache$DefaultDnsCacheEntry2.cause());
    }

    /* JADX INFO: renamed from: shouldReplaceAll, reason: avoid collision after fix types in other method */
    public boolean shouldReplaceAll2(DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry) {
        return defaultDnsCache$DefaultDnsCacheEntry.cause() != null;
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean shouldReplaceAll(DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry) {
        return shouldReplaceAll2(defaultDnsCache$DefaultDnsCacheEntry);
    }

    @Override // io.netty.resolver.dns.Cache
    public /* bridge */ /* synthetic */ boolean equals(DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry, DefaultDnsCache$DefaultDnsCacheEntry defaultDnsCache$DefaultDnsCacheEntry2) {
        return equals2(defaultDnsCache$DefaultDnsCacheEntry, defaultDnsCache$DefaultDnsCacheEntry2);
    }
}
