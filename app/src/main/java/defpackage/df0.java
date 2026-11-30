package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class df0 {
    public static void a(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=" + obj2);
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }

    public static int b(int i, String str) {
        if (i >= 0) {
            return i;
        }
        cf0.a(str, " cannot be negative but was: ", i);
        return 0;
    }

    public static long c(long j, String str) {
        if (j >= 0) {
            return j;
        }
        throw new IllegalArgumentException(str + " cannot be negative but was: " + j);
    }

    public static void d(int i, String str) {
        if (i > 0) {
            return;
        }
        cf0.a(str, " must be positive but was: ", i);
    }

    public static void e(boolean z) {
        fw3.t(z, "no calls to next() since the last call to remove()");
    }
}
