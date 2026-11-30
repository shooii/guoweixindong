package defpackage;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y26 extends AbstractCollection {
    public final Object a;
    public Collection b;
    public final y26 c;
    public final Collection d;
    public final /* synthetic */ h36 e;

    public y26(h36 h36Var, Object obj, Collection collection, y26 y26Var) {
        this.e = h36Var;
        this.a = obj;
        this.b = collection;
        this.c = y26Var;
        this.d = y26Var == null ? null : y26Var.b;
    }

    public final void a() {
        y26 y26Var = this.c;
        if (y26Var != null) {
            y26Var.a();
            return;
        }
        h36 h36Var = this.e;
        h36.zzn(h36Var).put(this.a, this.b);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzb();
        boolean zIsEmpty = this.b.isEmpty();
        boolean zAdd = this.b.add(obj);
        if (zAdd) {
            h36 h36Var = this.e;
            h36.zzq(h36Var, h36.zzg(h36Var) + 1);
            if (zIsEmpty) {
                a();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.b.addAll(collection);
        if (zAddAll) {
            int size2 = this.b.size();
            h36 h36Var = this.e;
            h36.zzq(h36Var, h36.zzg(h36Var) + (size2 - size));
            if (size == 0) {
                a();
                return true;
            }
        }
        return zAddAll;
    }

    public final void c() {
        y26 y26Var = this.c;
        if (y26Var != null) {
            y26Var.c();
        } else if (this.b.isEmpty()) {
            h36 h36Var = this.e;
            h36.zzn(h36Var).remove(this.a);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.b.clear();
        h36 h36Var = this.e;
        h36.zzq(h36Var, h36.zzg(h36Var) - size);
        c();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        zzb();
        return this.b.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        zzb();
        return this.b.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        zzb();
        return this.b.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        zzb();
        return this.b.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzb();
        return new v26(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        zzb();
        boolean zRemove = this.b.remove(obj);
        if (zRemove) {
            h36 h36Var = this.e;
            h36.zzq(h36Var, h36.zzg(h36Var) - 1);
            c();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.b.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.b.size();
            h36 h36Var = this.e;
            h36.zzq(h36Var, h36.zzg(h36Var) + (size2 - size));
            c();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.b.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.b.size();
            h36 h36Var = this.e;
            h36.zzq(h36Var, h36.zzg(h36Var) + (size2 - size));
            c();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        zzb();
        return this.b.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        zzb();
        return this.b.toString();
    }

    public final void zzb() {
        y26 y26Var = this.c;
        if (y26Var != null) {
            y26Var.zzb();
            y26 y26Var2 = this.c;
            if (y26Var2.b == this.d) {
                return;
            }
            td.a();
            return;
        }
        if (this.b.isEmpty()) {
            h36 h36Var = this.e;
            Collection collection = (Collection) h36.zzn(h36Var).get(this.a);
            if (collection != null) {
                this.b = collection;
            }
        }
    }
}
