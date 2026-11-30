package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class cg0$d extends AbstractSet {
    public final /* synthetic */ cg0 a;

    public cg0$d(cg0 cg0Var) {
        this.a = cg0Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        Map<Object, Object> mapDelegateOrNull = this.a.delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.entrySet().contains(obj);
        }
        if (obj instanceof Map$Entry) {
            Map$Entry map$Entry = (Map$Entry) obj;
            int iAccess$500 = cg0.access$500(this.a, map$Entry.getKey());
            if (iAccess$500 != -1 && ci3.a(cg0.access$600(this.a, iAccess$500), map$Entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public Iterator iterator() {
        return this.a.entrySetIterator();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iAccess$700;
        int iF;
        Map<Object, Object> mapDelegateOrNull = this.a.delegateOrNull();
        if (mapDelegateOrNull != null) {
            return mapDelegateOrNull.entrySet().remove(obj);
        }
        if (!(obj instanceof Map$Entry)) {
            return false;
        }
        Map$Entry map$Entry = (Map$Entry) obj;
        if (this.a.needsAllocArrays() || (iF = eg0.f(map$Entry.getKey(), map$Entry.getValue(), (iAccess$700 = cg0.access$700(this.a)), cg0.access$800(this.a), cg0.access$900(this.a), cg0.access$1000(this.a), cg0.access$1100(this.a))) == -1) {
            return false;
        }
        this.a.moveLastEntry(iF, iAccess$700);
        cg0.access$1210(this.a);
        this.a.incrementModCount();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return this.a.size();
    }
}
