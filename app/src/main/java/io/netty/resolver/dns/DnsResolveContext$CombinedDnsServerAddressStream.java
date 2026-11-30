package io.netty.resolver.dns;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$CombinedDnsServerAddressStream implements DnsServerAddressStream {
    private final DnsServerAddressStream originalStream;
    private final InetSocketAddress replaced;
    private Iterator<InetAddress> resolved;
    private final List<InetAddress> resolvedAddresses;
    final /* synthetic */ DnsResolveContext this$0;

    public DnsResolveContext$CombinedDnsServerAddressStream(DnsResolveContext dnsResolveContext, InetSocketAddress inetSocketAddress, List<InetAddress> list, DnsServerAddressStream dnsServerAddressStream) {
        this.this$0 = dnsResolveContext;
        this.replaced = inetSocketAddress;
        this.resolvedAddresses = list;
        this.originalStream = dnsServerAddressStream;
        this.resolved = list.iterator();
    }

    private InetSocketAddress nextResolved0() {
        return this.this$0.parent.newRedirectServerAddress(this.resolved.next());
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public DnsServerAddressStream duplicate() {
        return new DnsResolveContext$CombinedDnsServerAddressStream(this.this$0, this.replaced, this.resolvedAddresses, this.originalStream.duplicate());
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public InetSocketAddress next() {
        if (this.resolved.hasNext()) {
            return nextResolved0();
        }
        InetSocketAddress next = this.originalStream.next();
        if (!next.equals(this.replaced)) {
            return next;
        }
        this.resolved = this.resolvedAddresses.iterator();
        return nextResolved0();
    }

    @Override // io.netty.resolver.dns.DnsServerAddressStream
    public int size() {
        return (this.originalStream.size() + this.resolvedAddresses.size()) - 1;
    }
}
