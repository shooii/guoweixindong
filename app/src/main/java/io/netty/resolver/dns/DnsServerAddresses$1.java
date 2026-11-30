package io.netty.resolver.dns;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsServerAddresses$1 extends DefaultDnsServerAddresses {
    public DnsServerAddresses$1(String str, List list) {
        super(str, list);
    }

    @Override // io.netty.resolver.dns.DnsServerAddresses
    public DnsServerAddressStream stream() {
        return new SequentialDnsServerAddressStream(this.addresses, 0);
    }
}
