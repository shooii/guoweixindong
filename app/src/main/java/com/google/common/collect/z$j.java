package com.google.common.collect;

import defpackage.ci3;
import defpackage.fw3;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z$j extends p0$d {
    public abstract Map a();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        a().clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            Object key = map$Entry.getKey();
            Object objS = z.s(a(), key);
            if (ci3.a(objS, map$Entry.getValue()) && (objS != null || a().containsKey(key))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return a().isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        if (contains(obj) && (obj instanceof Map$Entry)) {
            return a().keySet().remove(((Map$Entry) obj).getKey());
        }
        return false;
    }

    @Override // com.google.common.collect.p0$d, java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(Collection collection) {
        try {
            return super.removeAll((Collection) fw3.n(collection));
        } catch (UnsupportedOperationException unused) {
            return p0.j(this, collection.iterator());
        }
    }

    @Override // com.google.common.collect.p0$d, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(Collection collection) {
        try {
            return super.retainAll((Collection) fw3.n(collection));
        } catch (UnsupportedOperationException unused) {
            HashSet hashSetG = p0.g(collection.size());
            for (Object obj : collection) {
                if (contains(obj) && (obj instanceof Map$Entry)) {
                    hashSetG.add(((Map$Entry) obj).getKey());
                }
            }
            return a().keySet().retainAll(hashSetG);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return a().size();
    }
}
