package io.netty.resolver.dns;

import java.net.InetSocketAddress;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SingletonDnsServerAddresses$1 implements DnsServerAddressStream {
    final /* synthetic */ SingletonDnsServerAddresses this$0;

    public SingletonDnsServerAddresses$1(SingletonDnsServerAddresses singletonDnsServerAddresses) {
        this.this$0 = singletonDnsServerAddresses;
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        return SingletonDnsServerAddresses.access$000(this.this$0);
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return 1;
    }

    public String toString() {
        return this.this$0.toString();
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public DnsServerAddressStream duplicate() {
        return this;
    }
}
