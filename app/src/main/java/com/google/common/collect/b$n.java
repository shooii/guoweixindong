package com.google.common.collect;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$n extends b$k implements Set {
    public final /* synthetic */ b f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$n(b bVar, Object obj, Set set) {
        super(bVar, obj, set, null);
        this.f = bVar;
    }

    @Override // com.google.common.collect.b$k, java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zI = p0.i((Set) this.b, collection);
        if (zI) {
            b.access$212(this.f, this.b.size() - size);
            h();
        }
        return zI;
    }
}
