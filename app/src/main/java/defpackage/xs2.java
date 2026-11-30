package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class xs2 {
    public static void a(boolean z, double d, RoundingMode roundingMode) {
        if (z) {
            return;
        }
        throw new ArithmeticException("rounded value is out of range for input " + d + " and rounding mode " + roundingMode);
    }

    public static void b(boolean z, String str, int i, int i2) {
        if (z) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + i + ", " + i2 + ")");
    }

    public static void c(boolean z, String str, long j, long j2) {
        if (z) {
            return;
        }
        throw new ArithmeticException("overflow: " + str + "(" + j + ", " + j2 + ")");
    }

    public static double d(String str, double d) {
        if (d >= 0.0d) {
            return d;
        }
        nd3.a(str, " (", d, ") must be >= 0");
        return 0.0d;
    }

    public static long e(String str, long j) {
        if (j >= 0) {
            return j;
        }
        md3.a(str, " (", j, ") must be >= 0");
        return 0L;
    }

    public static int f(String str, int i) {
        if (i > 0) {
            return i;
        }
        ld3.a(str, " (", i, ") must be > 0");
        return 0;
    }

    public static void g(boolean z) {
        if (!z) {
            throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
        }
    }
}
