package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ns0 implements ms0$d {
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    public ns0(ns0$a ns0_a) {
        this.b = ns0$a.a(ns0_a);
        this.c = ns0$a.b(ns0_a);
        this.d = ns0$a.c(ns0_a);
        this.e = ns0$a.d(ns0_a);
        this.f = ns0$a.e(ns0_a);
        this.g = ns0$a.f(ns0_a);
        this.h = ns0$a.g(ns0_a);
    }

    public static int b(int i, int i2, int i3) {
        return qc2.e(((((long) i) * ((long) i2)) * ((long) i3)) / 1000000);
    }

    public static int d(int i) {
        int iB = qd1.b(i);
        fw3.s(iB != -2147483647);
        return iB;
    }

    @Override // defpackage.ms0$d
    public int a(int i, int i2, int i3, int i4, int i5, int i6, double d) {
        return (((Math.max(i, (int) (((double) c(i, i2, i3, i4, i5, i6)) * d)) + i4) - 1) / i4) * i4;
    }

    public int c(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 == 0) {
            return g(i, i5, i4);
        }
        if (i3 == 1) {
            return e(i2);
        }
        if (i3 == 2) {
            return f(i2, i6);
        }
        ce4.a();
        return 0;
    }

    public int e(int i) {
        return qc2.e((((long) this.f) * ((long) d(i))) / 1000000);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0013  */
    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    public int f(int i, int i2) {
        int i3;
        int iD;
        int i4 = this.e;
        if (i != 5) {
            if (i == 8) {
                i3 = this.h;
            }
            if (i2 != -1) {
                iD = y92.c(i2, 8, RoundingMode.CEILING);
            } else {
                iD = d(i);
            }
            return qc2.e((((long) i4) * ((long) iD)) / 1000000);
        }
        i3 = this.g;
        i4 *= i3;
        if (i2 != -1) {
            iD = y92.c(i2, 8, RoundingMode.CEILING);
        } else {
            iD = d(i);
        }
        return qc2.e((((long) i4) * ((long) iD)) / 1000000);
    }

    public int g(int i, int i2, int i3) {
        return f85.n(i * this.d, b(this.b, i2, i3), b(this.c, i2, i3));
    }
}
