package com.google.common.collect;

import defpackage.df0;
import defpackage.fw3;
import defpackage.id2;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class e0 {
    public static boolean a(d0 d0Var, c cVar) {
        if (cVar.isEmpty()) {
            return false;
        }
        cVar.addTo(d0Var);
        return true;
    }

    public static boolean b(d0 d0Var, d0 d0Var2) {
        if (d0Var2 instanceof c) {
            return a(d0Var, (c) d0Var2);
        }
        if (d0Var2.isEmpty()) {
            return false;
        }
        for (d0$a d0_a : d0Var2.entrySet()) {
            d0Var.add(d0_a.getElement(), d0_a.getCount());
        }
        return true;
    }

    public static boolean c(d0 d0Var, Collection collection) {
        fw3.n(d0Var);
        fw3.n(collection);
        if (collection instanceof d0) {
            return b(d0Var, d(collection));
        }
        if (collection.isEmpty()) {
            return false;
        }
        return id2.a(d0Var, collection.iterator());
    }

    public static d0 d(Iterable iterable) {
        return (d0) iterable;
    }

    public static boolean e(d0 d0Var, Object obj) {
        if (obj == d0Var) {
            return true;
        }
        if (obj instanceof d0) {
            d0 d0Var2 = (d0) obj;
            if (d0Var.size() == d0Var2.size() && d0Var.entrySet().size() == d0Var2.entrySet().size()) {
                for (d0$a d0_a : d0Var2.entrySet()) {
                    if (d0Var.count(d0_a.getElement()) != d0_a.getCount()) {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static d0$a f(Object obj, int i) {
        return new e0$d(obj, i);
    }

    public static int g(Iterable iterable) {
        if (iterable instanceof d0) {
            return ((d0) iterable).elementSet().size();
        }
        return 11;
    }

    public static Iterator h(d0 d0Var) {
        return new e0$e(d0Var, d0Var.entrySet().iterator());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean i(d0 d0Var, Collection collection) {
        if (collection instanceof d0) {
            collection = ((d0) collection).elementSet();
        }
        return d0Var.elementSet().removeAll(collection);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean j(d0 d0Var, Collection collection) {
        fw3.n(collection);
        if (collection instanceof d0) {
            collection = ((d0) collection).elementSet();
        }
        return d0Var.elementSet().retainAll(collection);
    }

    public static int k(d0 d0Var, Object obj, int i) {
        df0.b(i, "count");
        int iCount = d0Var.count(obj);
        int i2 = i - iCount;
        if (i2 > 0) {
            d0Var.add(obj, i2);
            return iCount;
        }
        if (i2 < 0) {
            d0Var.remove(obj, -i2);
        }
        return iCount;
    }

    public static boolean l(d0 d0Var, Object obj, int i, int i2) {
        df0.b(i, "oldCount");
        df0.b(i2, "newCount");
        if (d0Var.count(obj) != i) {
            return false;
        }
        d0Var.setCount(obj, i2);
        return true;
    }
}
