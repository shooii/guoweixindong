package defpackage;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class vf4 extends uf4 {
    public static Set g(Set set, Iterable iterable) {
        set.getClass();
        iterable.getClass();
        Collection<?> collectionA = mf0.A(iterable);
        if (collectionA.isEmpty()) {
            return pf0.n0(set);
        }
        if (!(collectionA instanceof Set)) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(set);
            linkedHashSet.removeAll(collectionA);
            return linkedHashSet;
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Object obj : set) {
            if (!((Set) collectionA).contains(obj)) {
                linkedHashSet2.add(obj);
            }
        }
        return linkedHashSet2;
    }

    public static Set h(Set set, Iterable iterable) {
        int size;
        set.getClass();
        iterable.getClass();
        Integer numV = if0.v(iterable);
        if (numV != null) {
            size = set.size() + numV.intValue();
        } else {
            size = set.size() * 2;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(kr2.d(size));
        linkedHashSet.addAll(set);
        mf0.y(linkedHashSet, iterable);
        return linkedHashSet;
    }
}
