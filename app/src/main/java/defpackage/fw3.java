package defpackage;

import com.umeng.ccg.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class fw3 {
    public static String a(int i, int i2, String str) {
        if (i < 0) {
            return po4.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return po4.b("%s (%s) must be less than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        a.a("negative size: ", i2);
        return null;
    }

    public static String b(int i, int i2, String str) {
        if (i < 0) {
            return po4.b("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return po4.b("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        a.a("negative size: ", i2);
        return null;
    }

    public static String c(int i, int i2, int i3) {
        if (i < 0 || i > i3) {
            return b(i, i3, "start index");
        }
        return (i2 < 0 || i2 > i3) ? b(i2, i3, "end index") : po4.b("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
    }

    public static void d(boolean z) {
        if (z) {
            return;
        }
        ce4.a();
    }

    public static void e(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void f(boolean z, String str, char c) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, Character.valueOf(c)));
    }

    public static void g(boolean z, String str, int i) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, Integer.valueOf(i)));
    }

    public static void h(boolean z, String str, int i, int i2) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    public static void i(boolean z, String str, long j) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, Long.valueOf(j)));
    }

    public static void j(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, obj));
    }

    public static void k(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        xm5.a(po4.b(str, obj, obj2));
    }

    public static int l(int i, int i2) {
        return m(i, i2, a.H);
    }

    public static int m(int i, int i2, String str) {
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(a(i, i2, str));
        }
        return i;
    }

    public static Object n(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object o(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    public static int p(int i, int i2) {
        return q(i, i2, a.H);
    }

    public static int q(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(b(i, i2, str));
        }
        return i;
    }

    public static void r(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException(c(i, i2, i3));
        }
    }

    public static void s(boolean z) {
        if (z) {
            return;
        }
        mq5.a();
    }

    public static void t(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void u(boolean z, String str, char c, char c2) {
        if (z) {
            return;
        }
        uk5.a(po4.b(str, Character.valueOf(c), Character.valueOf(c2)));
    }

    public static void v(boolean z, String str, int i) {
        if (z) {
            return;
        }
        uk5.a(po4.b(str, Integer.valueOf(i)));
    }

    public static void w(boolean z, String str, Object obj) {
        if (z) {
            return;
        }
        uk5.a(po4.b(str, obj));
    }

    public static void x(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        uk5.a(po4.b(str, obj, obj2));
    }
}
