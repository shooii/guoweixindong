package io.netty.resolver.dns;

import defpackage.gv;
import java.net.InetSocketAddress;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DnsResolveContext$DnsAddressStreamList$1 implements Iterator<InetSocketAddress> {
    private int i;
    private final DnsServerAddressStream stream;
    final /* synthetic */ DnsResolveContext$DnsAddressStreamList this$0;

    public DnsResolveContext$DnsAddressStreamList$1(DnsResolveContext$DnsAddressStreamList dnsResolveContext$DnsAddressStreamList) {
        this.this$0 = dnsResolveContext$DnsAddressStreamList;
        this.stream = DnsResolveContext$DnsAddressStreamList.access$900(dnsResolveContext$DnsAddressStreamList).duplicate();
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.i < this.stream.size();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: next, reason: avoid collision after fix types in other method */
    public InetSocketAddress next2() {
        if (hasNext()) {
            this.i++;
            return this.stream.next();
        }
        gv.a();
        return null;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ InetSocketAddress next() {
        return next2();
    }
}
