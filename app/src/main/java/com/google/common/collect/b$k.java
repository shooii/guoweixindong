package com.google.common.collect;

import defpackage.fw3;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$k extends AbstractCollection {
    public final Object a;
    public Collection b;
    public final b$k c;
    public final Collection d;
    public final /* synthetic */ b e;

    public b$k(b bVar, Object obj, Collection collection, b$k b_k) {
        this.e = bVar;
        this.a = obj;
        this.b = collection;
        this.c = b_k;
        this.d = b_k == null ? null : b_k.d();
    }

    public void a() {
        b$k b_k = this.c;
        if (b_k != null) {
            b_k.a();
        } else {
            b.access$000(this.e).put(this.a, this.b);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean add(Object obj) {
        g();
        boolean zIsEmpty = this.b.isEmpty();
        boolean zAdd = this.b.add(obj);
        if (zAdd) {
            b.access$208(this.e);
            if (zIsEmpty) {
                a();
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.b.addAll(collection);
        if (zAddAll) {
            b.access$212(this.e, this.b.size() - size);
            if (size == 0) {
                a();
            }
        }
        return zAddAll;
    }

    public b$k c() {
        return this.c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.b.clear();
        b.access$220(this.e, size);
        h();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        g();
        return this.b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean containsAll(Collection collection) {
        g();
        return this.b.containsAll(collection);
    }

    public Collection d() {
        return this.b;
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        g();
        return this.b.equals(obj);
    }

    public Object f() {
        return this.a;
    }

    public void g() {
        Collection collection;
        b$k b_k = this.c;
        if (b_k != null) {
            b_k.g();
            if (this.c.d() == this.d) {
                return;
            }
            td.a();
            return;
        }
        if (!this.b.isEmpty() || (collection = (Collection) b.access$000(this.e).get(this.a)) == null) {
            return;
        }
        this.b = collection;
    }

    public void h() {
        b$k b_k = this.c;
        if (b_k != null) {
            b_k.h();
        } else if (this.b.isEmpty()) {
            b.access$000(this.e).remove(this.a);
        }
    }

    @Override // java.util.Collection
    public int hashCode() {
        g();
        return this.b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        g();
        return new b$k$a(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        g();
        boolean zRemove = this.b.remove(obj);
        if (zRemove) {
            b.access$210(this.e);
            h();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.b.removeAll(collection);
        if (zRemoveAll) {
            b.access$212(this.e, this.b.size() - size);
            h();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        fw3.n(collection);
        int size = size();
        boolean zRetainAll = this.b.retainAll(collection);
        if (zRetainAll) {
            b.access$212(this.e, this.b.size() - size);
            h();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        g();
        return this.b.size();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        g();
        return this.b.toString();
    }
}
