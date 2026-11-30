package com.google.common.collect;

import defpackage.df0;
import defpackage.f82;
import defpackage.fw3;
import defpackage.id2;
import defpackage.uv1;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class z {
    public static Object A(Map$Entry map$Entry) {
        if (map$Entry == null) {
            return null;
        }
        return map$Entry.getValue();
    }

    public static uv1 a(z$k z_k) {
        fw3.n(z_k);
        return new z$d(z_k);
    }

    public static uv1 b(z$k z_k) {
        fw3.n(z_k);
        return new z$b(z_k);
    }

    public static z$k c(uv1 uv1Var) {
        fw3.n(uv1Var);
        return new z$g(uv1Var);
    }

    public static uv1 d(z$k z_k, Object obj) {
        fw3.n(z_k);
        return new z$a(z_k, obj);
    }

    public static int e(int i) {
        if (i < 3) {
            df0.b(i, "expectedSize");
            return i + 1;
        }
        if (i < 1073741824) {
            return (int) Math.ceil(((double) i) / 0.75d);
        }
        return Integer.MAX_VALUE;
    }

    public static boolean f(Map map, Object obj) {
        return id2.e(l(map.entrySet().iterator()), obj);
    }

    public static boolean g(Map map, Object obj) {
        return id2.e(z(map.entrySet().iterator()), obj);
    }

    public static boolean h(Map map, Object obj) {
        if (map == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return map.entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    public static Map$Entry i(Object obj, Object obj2) {
        return new f82(obj, obj2);
    }

    public static r j(Collection collection) {
        r$b r_b = new r$b(collection.size());
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            r_b.h(it.next(), Integer.valueOf(i));
            i++;
        }
        return r_b.d();
    }

    public static uv1 k() {
        return z$i.KEY;
    }

    public static Iterator l(Iterator it) {
        return new z$e(it);
    }

    public static Object m(Map$Entry map$Entry) {
        if (map$Entry == null) {
            return null;
        }
        return map$Entry.getKey();
    }

    public static HashMap n() {
        return new HashMap();
    }

    public static IdentityHashMap o() {
        return new IdentityHashMap();
    }

    public static LinkedHashMap p(int i) {
        return new LinkedHashMap(e(i));
    }

    public static void q(Map map, Map map2) {
        for (Map$Entry map$Entry : map2.entrySet()) {
            map.put(map$Entry.getKey(), map$Entry.getValue());
        }
    }

    public static boolean r(Map map, Object obj) {
        fw3.n(map);
        try {
            return map.containsKey(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    public static Object s(Map map, Object obj) {
        fw3.n(map);
        try {
            return map.get(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static Object t(Map map, Object obj) {
        fw3.n(map);
        try {
            return map.remove(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return null;
        }
    }

    public static String u(Map map) {
        StringBuilder sbB = i.b(map.size());
        sbB.append('{');
        boolean z = true;
        for (Map$Entry map$Entry : map.entrySet()) {
            if (!z) {
                sbB.append(", ");
            }
            sbB.append(map$Entry.getKey());
            sbB.append('=');
            sbB.append(map$Entry.getValue());
            z = false;
        }
        sbB.append('}');
        return sbB.toString();
    }

    public static Map v(Map map, z$k z_k) {
        return new z$p(map, z_k);
    }

    public static Map$Entry w(z$k z_k, Map$Entry map$Entry) {
        fw3.n(z_k);
        fw3.n(map$Entry);
        return new z$c(map$Entry, z_k);
    }

    public static Map x(Map map, uv1 uv1Var) {
        return v(map, c(uv1Var));
    }

    public static uv1 y() {
        return z$i.VALUE;
    }

    public static Iterator z(Iterator it) {
        return new z$f(it);
    }
}
