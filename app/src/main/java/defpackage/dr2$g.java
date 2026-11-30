package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dr2$g extends AbstractSet {
    public final /* synthetic */ dr2 a;

    public dr2$g(dr2 dr2Var) {
        this.a = dr2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Map$Entry map$Entry;
        Object key;
        Object obj2;
        return (obj instanceof Map$Entry) && (key = (map$Entry = (Map$Entry) obj).getKey()) != null && (obj2 = this.a.get(key)) != null && this.a.valueEquivalence().equivalent(map$Entry.getValue(), obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return new dr2$f(this.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        Map$Entry map$Entry;
        Object key;
        return (obj instanceof Map$Entry) && (key = (map$Entry = (Map$Entry) obj).getKey()) != null && this.a.remove(key, map$Entry.getValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.a.size();
    }
}
