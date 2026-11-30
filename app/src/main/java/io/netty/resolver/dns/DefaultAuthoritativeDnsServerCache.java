package io.netty.resolver.dns;

import io.netty.channel.EventLoop;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.net.InetSocketAddress;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultAuthoritativeDnsServerCache implements AuthoritativeDnsServerCache {
    private final Comparator<InetSocketAddress> comparator;
    private final int maxTtl;
    private final int minTtl;
    private final Cache<InetSocketAddress> resolveCache;

    public DefaultAuthoritativeDnsServerCache(int i, int i2, Comparator<InetSocketAddress> comparator) {
        this.resolveCache = new DefaultAuthoritativeDnsServerCache$1(this);
        int i3 = Cache.MAX_SUPPORTED_TTL_SECS;
        this.minTtl = Math.min(i3, ObjectUtil.checkPositiveOrZero(i, "minTtl"));
        this.maxTtl = Math.min(i3, ObjectUtil.checkPositive(i2, "maxTtl"));
        if (i <= i2) {
            this.comparator = comparator;
        } else {
            qh0.a("minTtl: ", i, ", maxTtl: ", i2, " (expected: 0 <= minTtl <= maxTtl)");
            throw null;
        }
    }

    public static /* synthetic */ Comparator access$000(DefaultAuthoritativeDnsServerCache defaultAuthoritativeDnsServerCache) {
        return defaultAuthoritativeDnsServerCache.comparator;
    }

    @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
    public void cache(String str, InetSocketAddress inetSocketAddress, long j, EventLoop eventLoop) {
        ObjectUtil.checkNotNull(str, "hostname");
        ObjectUtil.checkNotNull(inetSocketAddress, "address");
        ObjectUtil.checkNotNull(eventLoop, "loop");
        if (PlatformDependent.javaVersion() < 7 || inetSocketAddress.getHostString() != null) {
            this.resolveCache.cache(str, inetSocketAddress, Math.max(this.minTtl, (int) Math.min(this.maxTtl, j)), eventLoop);
        }
    }

    @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
    public boolean clear(String str) {
        return this.resolveCache.clear((String) ObjectUtil.checkNotNull(str, "hostname"));
    }

    @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
    public DnsServerAddressStream get(String str) {
        ObjectUtil.checkNotNull(str, "hostname");
        List<? extends InetSocketAddress> list = this.resolveCache.get(str);
        if (list == null || list.isEmpty()) {
            return null;
        }
        return new SequentialDnsServerAddressStream(list, 0);
    }

    public String toString() {
        return "DefaultAuthoritativeDnsServerCache(minTtl=" + this.minTtl + ", maxTtl=" + this.maxTtl + ", cached nameservers=" + this.resolveCache.size() + ')';
    }

    @Override // io.netty.resolver.dns.AuthoritativeDnsServerCache
    public void clear() {
        this.resolveCache.clear();
    }

    public DefaultAuthoritativeDnsServerCache() {
        this(0, Cache.MAX_SUPPORTED_TTL_SECS, null);
    }
}
