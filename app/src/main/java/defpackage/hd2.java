package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class hd2 {
    public static boolean a(Collection collection, Iterable iterable) {
        return iterable instanceof Collection ? collection.addAll((Collection) iterable) : id2.a(collection, ((Iterable) fw3.n(iterable)).iterator());
    }

    public static boolean b(Iterable iterable, jw3 jw3Var) {
        return id2.b(iterable.iterator(), jw3Var);
    }

    public static Collection c(Iterable iterable) {
        return iterable instanceof Collection ? (Collection) iterable : dm2.i(iterable.iterator());
    }

    public static Iterable d(Iterable iterable, Iterable iterable2) {
        return tq1.a(iterable, iterable2);
    }

    public static Object e(Iterable iterable, Object obj) {
        return id2.m(iterable.iterator(), obj);
    }

    public static Object f(Iterable iterable) {
        if (!(iterable instanceof List)) {
            return id2.l(iterable.iterator());
        }
        List list = (List) iterable;
        if (!list.isEmpty()) {
            return g(list);
        }
        gv.a();
        return null;
    }

    public static Object g(List list) {
        return list.get(list.size() - 1);
    }

    public static Object h(Iterable iterable) {
        return id2.n(iterable.iterator());
    }

    public static boolean i(Iterable iterable) {
        return iterable instanceof Collection ? ((Collection) iterable).isEmpty() : !iterable.iterator().hasNext();
    }

    public static boolean j(Iterable iterable, jw3 jw3Var) {
        return ((iterable instanceof RandomAccess) && (iterable instanceof List)) ? k((List) iterable, (jw3) fw3.n(jw3Var)) : id2.s(iterable.iterator(), jw3Var);
    }

    public static boolean k(List list, jw3 jw3Var) {
        int i = 0;
        int i2 = 0;
        while (i < list.size()) {
            Object obj = list.get(i);
            if (!jw3Var.apply(obj)) {
                if (i > i2) {
                    try {
                        list.set(i2, obj);
                    } catch (IllegalArgumentException unused) {
                        l(list, jw3Var, i2, i);
                        return true;
                    } catch (UnsupportedOperationException unused2) {
                        l(list, jw3Var, i2, i);
                        return true;
                    }
                }
                i2++;
            }
            i++;
        }
        list.subList(i2, list.size()).clear();
        return i != i2;
    }

    public static void l(List list, jw3 jw3Var, int i, int i2) {
        for (int size = list.size() - 1; size > i2; size--) {
            if (jw3Var.apply(list.get(size))) {
                list.remove(size);
            }
        }
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            list.remove(i3);
        }
    }

    public static Object[] m(Iterable iterable) {
        return c(iterable).toArray();
    }

    public static Object[] n(Iterable iterable, Object[] objArr) {
        return c(iterable).toArray(objArr);
    }

    public static String o(Iterable iterable) {
        return id2.w(iterable.iterator());
    }
}
