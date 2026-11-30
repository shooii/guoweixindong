package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class lr2 extends kr2 {
    public static Map g() {
        u71 u71Var = u71.INSTANCE;
        u71Var.getClass();
        return u71Var;
    }

    public static Map h(ep3... ep3VarArr) {
        ep3VarArr.getClass();
        return ep3VarArr.length > 0 ? q(ep3VarArr, new LinkedHashMap(kr2.d(ep3VarArr.length))) : g();
    }

    public static Map i(ep3... ep3VarArr) {
        ep3VarArr.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(kr2.d(ep3VarArr.length));
        m(linkedHashMap, ep3VarArr);
        return linkedHashMap;
    }

    public static final Map j(Map map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? map : kr2.f(map);
        }
        return g();
    }

    public static Map k(Map map, Map map2) {
        map.getClass();
        map2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.putAll(map2);
        return linkedHashMap;
    }

    public static final void l(Map map, Iterable iterable) {
        map.getClass();
        iterable.getClass();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ep3 ep3Var = (ep3) it.next();
            map.put(ep3Var.component1(), ep3Var.component2());
        }
    }

    public static final void m(Map map, ep3[] ep3VarArr) {
        map.getClass();
        ep3VarArr.getClass();
        for (ep3 ep3Var : ep3VarArr) {
            map.put(ep3Var.component1(), ep3Var.component2());
        }
    }

    public static Map n(Iterable iterable) {
        iterable.getClass();
        if (!(iterable instanceof Collection)) {
            return j(o(iterable, new LinkedHashMap()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return g();
        }
        if (size != 1) {
            return o(iterable, new LinkedHashMap(kr2.d(collection.size())));
        }
        return kr2.e((ep3) (iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next()));
    }

    public static final Map o(Iterable iterable, Map map) {
        iterable.getClass();
        map.getClass();
        l(map, iterable);
        return map;
    }

    public static Map p(Map map) {
        map.getClass();
        int size = map.size();
        if (size != 0) {
            return size != 1 ? r(map) : kr2.f(map);
        }
        return g();
    }

    public static final Map q(ep3[] ep3VarArr, Map map) {
        ep3VarArr.getClass();
        map.getClass();
        m(map, ep3VarArr);
        return map;
    }

    public static Map r(Map map) {
        map.getClass();
        return new LinkedHashMap(map);
    }
}
