package com.google.common.collect;

import defpackage.id2;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$e extends z$m {
    public final /* synthetic */ b b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b$e(b bVar, Map map) {
        super(map);
        this.b = bVar;
    }

    @Override // com.google.common.collect.z$m, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        id2.c(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(Collection collection) {
        return a().keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return this == obj || a().keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public int hashCode() {
        return a().keySet().hashCode();
    }

    @Override // com.google.common.collect.z$m, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new b$e$a(this, a().entrySet().iterator());
    }

    @Override // com.google.common.collect.z$m, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int size;
        Collection collection = (Collection) a().remove(obj);
        if (collection != null) {
            size = collection.size();
            collection.clear();
            b.access$220(this.b, size);
        } else {
            size = 0;
        }
        return size > 0;
    }
}
