package io.netty.resolver.dns;

import io.netty.util.internal.PlatformDependent;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsServerAddressStreamProviders$DefaultProviderHolder$1 implements DnsServerAddressStreamProvider {
    private volatile DnsServerAddressStreamProvider currentProvider = provider();
    private final AtomicLong lastRefresh = new AtomicLong(System.nanoTime());

    private DnsServerAddressStreamProvider provider() {
        return PlatformDependent.isWindows() ? DefaultDnsServerAddressStreamProvider.INSTANCE : UnixResolverDnsServerAddressStreamProvider.parseSilently();
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStreamProvider
    public DnsServerAddressStream nameServerAddressStream(String str) {
        long j = this.lastRefresh.get();
        DnsServerAddressStreamProvider dnsServerAddressStreamProviderProvider = this.currentProvider;
        if (System.nanoTime() - j > DnsServerAddressStreamProviders$DefaultProviderHolder.access$000() && this.lastRefresh.compareAndSet(j, System.nanoTime())) {
            dnsServerAddressStreamProviderProvider = provider();
            this.currentProvider = dnsServerAddressStreamProviderProvider;
        }
        return dnsServerAddressStreamProviderProvider.nameServerAddressStream(str);
    }
}
