package com.google.common.collect;

import defpackage.b33;
import defpackage.df0;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c0$d extends e {
    public final b33 a;

    public c0$d(b33 b33Var) {
        this.a = b33Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        this.a.clear();
    }

    @Override // com.google.common.collect.e, java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public boolean contains(Object obj) {
        return this.a.containsKey(obj);
    }

    @Override // com.google.common.collect.d0
    public int count(Object obj) {
        Collection collection = (Collection) z.s(this.a.asMap(), obj);
        if (collection == null) {
            return 0;
        }
        return collection.size();
    }

    @Override // com.google.common.collect.e
    public int distinctElements() {
        return this.a.asMap().size();
    }

    @Override // com.google.common.collect.e
    public Iterator elementIterator() {
        throw new AssertionError("should never be called");
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public Set elementSet() {
        return this.a.keySet();
    }

    @Override // com.google.common.collect.e
    public Iterator entryIterator() {
        return new c0$d$a(this, this.a.asMap().entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return z.l(this.a.entries().iterator());
    }

    @Override // com.google.common.collect.e, com.google.common.collect.d0
    public int remove(Object obj, int i) {
        df0.b(i, "occurrences");
        if (i == 0) {
            return count(obj);
        }
        Collection collection = (Collection) z.s(this.a.asMap(), obj);
        if (collection == null) {
            return 0;
        }
        int size = collection.size();
        if (i >= size) {
            collection.clear();
            return size;
        }
        Iterator it = collection.iterator();
        for (int i2 = 0; i2 < i; i2++) {
            it.next();
            it.remove();
        }
        return size;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, com.google.common.collect.d0
    public int size() {
        return this.a.size();
    }
}
