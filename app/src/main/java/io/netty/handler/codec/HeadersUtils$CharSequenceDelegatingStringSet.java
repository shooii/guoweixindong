package io.netty.handler.codec;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HeadersUtils$CharSequenceDelegatingStringSet extends HeadersUtils$DelegatingStringSet<CharSequence> {
    public HeadersUtils$CharSequenceDelegatingStringSet(Set<CharSequence> set) {
        super(set);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return add((String) obj);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(Collection<? extends String> collection) {
        return this.allNames.addAll((Collection<? extends T>) collection);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public boolean add(String str) {
        return this.allNames.add((T) str);
    }
}
