package io.netty.resolver.dns;

import java.net.InetSocketAddress;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DnsResolveContext$DnsAddressStreamList extends AbstractList<InetSocketAddress> {
    private List<InetSocketAddress> addresses;
    private final DnsServerAddressStream duplicate;

    public DnsResolveContext$DnsAddressStreamList(DnsServerAddressStream dnsServerAddressStream) {
        this.duplicate = dnsServerAddressStream.duplicate();
    }

    public static /* synthetic */ DnsServerAddressStream access$900(DnsResolveContext$DnsAddressStreamList dnsResolveContext$DnsAddressStreamList) {
        return dnsResolveContext$DnsAddressStreamList.duplicate;
    }

    @Override // java.util.AbstractList, java.util.List
    public InetSocketAddress get(int i) {
        if (this.addresses == null) {
            DnsServerAddressStream dnsServerAddressStreamDuplicate = this.duplicate.duplicate();
            this.addresses = new ArrayList(size());
            for (int i2 = 0; i2 < dnsServerAddressStreamDuplicate.size(); i2++) {
                this.addresses.add(dnsServerAddressStreamDuplicate.next());
            }
        }
        return this.addresses.get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<InetSocketAddress> iterator() {
        return new DnsResolveContext$DnsAddressStreamList$1(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.duplicate.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}
