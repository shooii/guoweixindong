package io.netty.resolver.dns.macos;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MacOSDnsServerAddressStreamProvider$1 implements Comparator<DnsResolver> {
    /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
    public int compare2(DnsResolver dnsResolver, DnsResolver dnsResolver2) {
        if (dnsResolver.searchOrder() < dnsResolver2.searchOrder()) {
            return 1;
        }
        return dnsResolver.searchOrder() == dnsResolver2.searchOrder() ? 0 : -1;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(DnsResolver dnsResolver, DnsResolver dnsResolver2) {
        return compare2(dnsResolver, dnsResolver2);
    }
}
