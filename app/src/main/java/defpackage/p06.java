package defpackage;

import com.umeng.ccg.a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p06 {
    public static int a(int i, int i2, String str) {
        String strA;
        if (i >= 0 && i < i2) {
            return i;
        }
        if (i < 0) {
            strA = k16.a("%s (%s) must not be negative", a.H, Integer.valueOf(i));
        } else {
            if (i2 < 0) {
                a.a("negative size: ", i2);
                return 0;
            }
            strA = k16.a("%s (%s) must be less than size (%s)", a.H, Integer.valueOf(i), Integer.valueOf(i2));
        }
        throw new IndexOutOfBoundsException(strA);
    }

    public static int b(int i, int i2, String str) {
        if (i < 0 || i > i2) {
            throw new IndexOutOfBoundsException(f(i, i2, a.H));
        }
        return i;
    }

    public static void c(boolean z) {
        if (z) {
            return;
        }
        ce4.a();
    }

    public static void d(int i, int i2, int i3) {
        String strF;
        if (i < 0 || i2 < i || i2 > i3) {
            if (i < 0 || i > i3) {
                strF = f(i, i3, "start index");
            } else {
                strF = (i2 < 0 || i2 > i3) ? f(i2, i3, "end index") : k16.a("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i));
            }
            throw new IndexOutOfBoundsException(strF);
        }
    }

    public static void e(boolean z, Object obj) {
        if (z) {
            return;
        }
        uk5.a((String) obj);
    }

    public static String f(int i, int i2, String str) {
        if (i < 0) {
            return k16.a("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return k16.a("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        a.a("negative size: ", i2);
        return null;
    }
}
