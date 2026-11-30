package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class id2 {
    public static boolean a(Collection collection, Iterator it) {
        fw3.n(collection);
        fw3.n(it);
        boolean zAdd = false;
        while (it.hasNext()) {
            zAdd |= collection.add(it.next());
        }
        return zAdd;
    }

    public static boolean b(Iterator it, jw3 jw3Var) {
        return o(it, jw3Var) != -1;
    }

    public static void c(Iterator it) {
        fw3.n(it);
        while (it.hasNext()) {
            it.next();
            it.remove();
        }
    }

    public static Iterator d(Iterator it) {
        return new id2$e(it);
    }

    public static boolean e(Iterator it, Object obj) {
        if (obj == null) {
            while (it.hasNext()) {
                if (it.next() == null) {
                    return true;
                }
            }
            return false;
        }
        while (it.hasNext()) {
            if (obj.equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(Iterator it, Iterator it2) {
        while (it.hasNext()) {
            if (!it2.hasNext() || !ci3.a(it.next(), it2.next())) {
                return false;
            }
        }
        return !it2.hasNext();
    }

    public static e65 g() {
        return h();
    }

    public static f65 h() {
        return id2$d.d;
    }

    public static Iterator i() {
        return id2$f.INSTANCE;
    }

    public static e65 j(Iterator it, jw3 jw3Var) {
        fw3.n(it);
        fw3.n(jw3Var);
        return new id2$b(it, jw3Var);
    }

    public static Object k(Iterator it, jw3 jw3Var) {
        fw3.n(it);
        fw3.n(jw3Var);
        while (it.hasNext()) {
            Object next = it.next();
            if (jw3Var.apply(next)) {
                return next;
            }
        }
        gv.a();
        return null;
    }

    public static Object l(Iterator it) {
        Object next;
        do {
            next = it.next();
        } while (it.hasNext());
        return next;
    }

    public static Object m(Iterator it, Object obj) {
        return it.hasNext() ? it.next() : obj;
    }

    public static Object n(Iterator it) {
        Object next = it.next();
        if (!it.hasNext()) {
            return next;
        }
        StringBuilder sb = new StringBuilder("expected one element but was: <");
        sb.append(next);
        for (int i = 0; i < 4 && it.hasNext(); i++) {
            sb.append(", ");
            sb.append(it.next());
        }
        if (it.hasNext()) {
            sb.append(", ...");
        }
        sb.append('>');
        throw new IllegalArgumentException(sb.toString());
    }

    public static int o(Iterator it, jw3 jw3Var) {
        fw3.o(jw3Var, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (jw3Var.apply(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static gq3 p(Iterator it) {
        return it instanceof id2$g ? (id2$g) it : new id2$g(it);
    }

    public static Object q(Iterator it) {
        if (!it.hasNext()) {
            return null;
        }
        Object next = it.next();
        it.remove();
        return next;
    }

    public static boolean r(Iterator it, Collection collection) {
        fw3.n(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean s(Iterator it, jw3 jw3Var) {
        fw3.n(jw3Var);
        boolean z = false;
        while (it.hasNext()) {
            if (jw3Var.apply(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static boolean t(Iterator it, Collection collection) {
        fw3.n(collection);
        boolean z = false;
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    public static e65 u(Object obj) {
        return new id2$h(obj);
    }

    public static int v(Iterator it) {
        long j = 0;
        while (it.hasNext()) {
            it.next();
            j++;
        }
        return qc2.m(j);
    }

    public static String w(Iterator it) {
        StringBuilder sb = new StringBuilder("[");
        boolean z = true;
        while (it.hasNext()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(it.next());
            z = false;
        }
        sb.append(']');
        return sb.toString();
    }

    public static Iterator x(Iterator it, uv1 uv1Var) {
        fw3.n(uv1Var);
        return new id2$c(it, uv1Var);
    }

    public static e65 y(Iterator it) {
        fw3.n(it);
        return it instanceof e65 ? (e65) it : new id2$a(it);
    }
}
