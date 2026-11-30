package defpackage;

import com.huawei.hms.framework.common.ExceptionCode;
import com.tencent.bugly.BuglyStrategy$a;
import com.umeng.ccg.c;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class y92 {
    public static final byte[] a = {9, 9, 9, 8, 8, 8, 7, 7, 7, 6, 6, 6, 6, 5, 5, 5, 4, 4, 4, 3, 3, 3, 3, 2, 2, 2, 1, 1, 1, 0, 0, 0, 0};
    public static final int[] b = {1, 10, 100, 1000, 10000, BuglyStrategy$a.MAX_USERDATA_VALUE_LENGTH, 1000000, ExceptionCode.CRASH_EXCEPTION, 100000000, 1000000000};
    public static final int[] c = {3, 31, c.A, 3162, 31622, 316227, 3162277, 31622776, 316227766, Integer.MAX_VALUE};
    public static final int[] d = {1, 1, 2, 6, 24, UMErrorCode.E_UM_BE_NOT_MAINPROCESS, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600};
    public static int[] e = {Integer.MAX_VALUE, Integer.MAX_VALUE, 65536, 2345, 477, 193, 110, 75, 58, 49, 43, 39, 37, 35, 34, 34, 33};

    public static int a(int i, int i2) {
        long j = ((long) i) + ((long) i2);
        int i3 = (int) j;
        xs2.b(j == ((long) i3), "checkedAdd", i, i2);
        return i3;
    }

    public static int b(int i, int i2) {
        long j = ((long) i) * ((long) i2);
        int i3 = (int) j;
        xs2.b(j == ((long) i3), "checkedMultiply", i, i2);
        return i3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static int c(int i, int i2, RoundingMode roundingMode) {
        fw3.n(roundingMode);
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (y92$a.a[roundingMode.ordinal()]) {
            case 1:
                xs2.g(i4 == 0);
                return i3;
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                return i3 + i5;
            case 4:
                return i3 + i5;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                return i3 + i5;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    if (roundingMode != RoundingMode.HALF_UP) {
                        if (!((roundingMode == RoundingMode.HALF_EVEN) & ((i3 & 1) != 0))) {
                            return i3;
                        }
                    }
                } else if (iAbs2 <= 0) {
                    return i3;
                }
                return i3 + i5;
            default:
                mj5.a();
                return 0;
        }
    }

    public static boolean d(int i) {
        return (i > 0) & ((i & (i + (-1))) == 0);
    }

    public static int e(int i, int i2) {
        return (~(~(i - i2))) >>> 31;
    }

    public static int f(int i, RoundingMode roundingMode) {
        xs2.f("x", i);
        switch (y92$a.a[roundingMode.ordinal()]) {
            case 1:
                xs2.g(d(i));
                break;
            case 2:
            case 3:
                break;
            case 4:
            case 5:
                return 32 - Integer.numberOfLeadingZeros(i - 1);
            case 6:
            case 7:
            case 8:
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i);
                return (31 - iNumberOfLeadingZeros) + e((-1257966797) >>> iNumberOfLeadingZeros, i);
            default:
                mj5.a();
                return 0;
        }
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static int g(int i, int i2) {
        return qc2.m(((long) i) + ((long) i2));
    }

    public static int h(int i, int i2) {
        return qc2.m(((long) i) * ((long) i2));
    }
}
