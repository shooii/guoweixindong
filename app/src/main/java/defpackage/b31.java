package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class b31 {
    public static final double a = Math.log(2.0d);
    public static final double[] b = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    public static boolean a(double d, double d2, double d3) {
        xs2.d("tolerance", d3);
        if (Math.copySign(d - d2, 1.0d) <= d3 || d == d2) {
            return true;
        }
        return Double.isNaN(d) && Double.isNaN(d2);
    }

    public static boolean b(double d) {
        if (e31.b(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(e31.a(d)) <= Math.getExponent(d);
        }
        return false;
    }

    public static boolean c(double d) {
        if (d > 0.0d && e31.b(d)) {
            long jA = e31.a(d);
            if ((jA & (jA - 1)) == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:29:0x0069  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    public static int d(double d, RoundingMode roundingMode) {
        boolean zC;
        boolean z = false;
        fw3.e(d > 0.0d && e31.b(d), "x must be positive and finite");
        int exponent = Math.getExponent(d);
        if (!e31.c(d)) {
            return d(d * 4.503599627370496E15d, roundingMode) - 52;
        }
        switch (b31$a.a[roundingMode.ordinal()]) {
            case 1:
                xs2.g(c(d));
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 2:
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 3:
                z = !c(d);
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 4:
                z = exponent < 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 5:
                z = exponent >= 0;
                zC = c(d);
                z &= !zC;
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            case 6:
            case 7:
            case 8:
                double d2 = e31.d(d);
                if (d2 * d2 > 2.0d) {
                    z = true;
                }
                if (z) {
                    return exponent + 1;
                }
                return exponent;
            default:
                mj5.a();
                return 0;
        }
    }

    public static double e(double d, RoundingMode roundingMode) {
        if (!e31.b(d)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (b31$a.a[roundingMode.ordinal()]) {
            case 1:
                xs2.g(b(d));
                return d;
            case 2:
                return (d >= 0.0d || b(d)) ? d : ((long) d) - 1;
            case 3:
                return (d <= 0.0d || b(d)) ? d : ((long) d) + 1;
            case 4:
                return d;
            case 5:
                if (b(d)) {
                    return d;
                }
                return ((long) d) + ((long) (d > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d);
            case 7:
                double dRint = Math.rint(d);
                return Math.abs(d - dRint) == 0.5d ? d + Math.copySign(0.5d, d) : dRint;
            case 8:
                double dRint2 = Math.rint(d);
                return Math.abs(d - dRint2) == 0.5d ? d : dRint2;
            default:
                mj5.a();
                return 0.0d;
        }
    }

    public static long f(double d, RoundingMode roundingMode) {
        double dE = e(d, roundingMode);
        xs2.a(((-9.223372036854776E18d) - dE < 1.0d) & (dE < 9.223372036854776E18d), d, roundingMode);
        return (long) dE;
    }
}
