package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gi6 extends AbstractSet {
    public final /* synthetic */ mi6 a;

    public /* synthetic */ gi6(mi6 mi6Var, di6 di6Var) {
        this.a = mi6Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        Map$Entry map$Entry = (Map$Entry) obj;
        if (contains(map$Entry)) {
            return false;
        }
        this.a.f((Comparable) map$Entry.getKey(), map$Entry.getValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        Map$Entry map$Entry = (Map$Entry) obj;
        Object obj2 = this.a.get(map$Entry.getKey());
        Object value = map$Entry.getValue();
        if (obj2 != value) {
            return obj2 != null && obj2.equals(value);
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new ai6(this.a, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Map$Entry map$Entry = (Map$Entry) obj;
        if (!contains(map$Entry)) {
            return false;
        }
        this.a.remove(map$Entry.getKey());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.a.size();
    }
}
