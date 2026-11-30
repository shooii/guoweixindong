package io.netty.resolver.dns;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultDnsCache$DnsCacheEntryList extends AbstractList<DnsCacheEntry> {
    private final List<? extends DnsCacheEntry> entries;

    public DefaultDnsCache$DnsCacheEntryList(List<? extends DnsCacheEntry> list) {
        this.entries = list;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        return obj instanceof DefaultDnsCache$DnsCacheEntryList ? this.entries.equals(((DefaultDnsCache$DnsCacheEntryList) obj).entries) : super.equals(obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public DnsCacheEntry get(int i) {
        return ((DefaultDnsCache$DefaultDnsCacheEntry) this.entries.get(i)).copyIfNeeded();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        return super.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.entries.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int i) {
        return get(i);
    }
}
