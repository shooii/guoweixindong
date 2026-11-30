package com.google.common.collect;

import defpackage.ci3;
import defpackage.fw3;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class z$q extends AbstractCollection {
    public final Map a;

    public z$q(Map map) {
        this.a = (Map) fw3.n(map);
    }

    public final Map a() {
        return this.a;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        a().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        return a().containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        return a().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return z.z(a().entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        try {
            return super.remove(obj);
        } catch (UnsupportedOperationException unused) {
            for (Map$Entry map$Entry : a().entrySet()) {
                if (ci3.a(obj, map$Entry.getValue())) {
                    a().remove(map$Entry.getKey());
                    return true;
                }
            }
            return false;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        try {
            return super.removeAll((Collection) fw3.n(collection));
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetF = p0.f();
            for (Map$Entry map$Entry : a().entrySet()) {
                if (collection.contains(map$Entry.getValue())) {
                    hashSetF.add(map$Entry.getKey());
                }
            }
            return a().keySet().removeAll(hashSetF);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        try {
            return super.retainAll((Collection) fw3.n(collection));
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetF = p0.f();
            for (Map$Entry map$Entry : a().entrySet()) {
                if (collection.contains(map$Entry.getValue())) {
                    hashSetF.add(map$Entry.getKey());
                }
            }
            return a().keySet().retainAll(hashSetF);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        return a().size();
    }
}
