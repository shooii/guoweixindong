package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class hf0 extends gf0 {
    public static final Collection g(Object[] objArr, boolean z) {
        objArr.getClass();
        return new id(objArr, z);
    }

    public static /* synthetic */ Collection h(Object[] objArr, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return g(objArr, z);
    }

    public static final int i(List list, Comparable comparable, int i, int i2) {
        list.getClass();
        r(list.size(), i, i2);
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int iA = kg0.a((Comparable) list.get(i4), comparable);
            if (iA < 0) {
                i = i4 + 1;
            } else {
                if (iA <= 0) {
                    return i4;
                }
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    public static /* synthetic */ int j(List list, Comparable comparable, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = list.size();
        }
        return i(list, comparable, i, i2);
    }

    public static List k() {
        return t71.INSTANCE;
    }

    public static ba2 l(Collection collection) {
        collection.getClass();
        return new ba2(0, collection.size() - 1);
    }

    public static int m(List list) {
        list.getClass();
        return list.size() - 1;
    }

    public static List n(Object... objArr) {
        objArr.getClass();
        return objArr.length > 0 ? ae.c(objArr) : k();
    }

    public static List o(Object... objArr) {
        objArr.getClass();
        return be.s(objArr);
    }

    public static List p(Object... objArr) {
        objArr.getClass();
        return objArr.length == 0 ? new ArrayList() : new ArrayList(g(objArr, true));
    }

    public static final List q(List list) {
        list.getClass();
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : gf0.e(list.get(0));
        }
        return k();
    }

    public static final void r(int i, int i2, int i3) {
        if (i2 > i3) {
            qh0.a("fromIndex (", i2, ") is greater than toIndex (", i3, ").");
            return;
        }
        if (i2 < 0) {
            fe.a("fromIndex (", i2, ") is less than zero.");
            return;
        }
        if (i3 <= i) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + i + ").");
    }

    public static void s() {
        throw new ArithmeticException("Count overflow has happened.");
    }

    public static void t() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
