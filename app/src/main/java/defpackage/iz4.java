package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class iz4 {
    public static final iz4 a = new iz4$a();
    public static final String b = f85.A0(0);
    public static final String c = f85.A0(1);
    public static final String d = f85.A0(2);

    public int a(boolean z) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int i, iz4$b iz4_b, iz4$c iz4_c, int i2, boolean z) {
        int i3 = f(i, iz4_b).c;
        if (n(i3, iz4_c).o != i) {
            return i + 1;
        }
        int iE = e(i3, i2, z);
        if (iE == -1) {
            return -1;
        }
        return n(iE, iz4_c).n;
    }

    public int e(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == c(z)) {
                return -1;
            }
            return i + 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == c(z) ? a(z) : i + 1;
        }
        mq5.a();
        return 0;
    }

    public boolean equals(Object obj) {
        int iC;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iz4)) {
            return false;
        }
        iz4 iz4Var = (iz4) obj;
        if (iz4Var.p() != p() || iz4Var.i() != i()) {
            return false;
        }
        iz4$c iz4_c = new iz4$c();
        iz4$b iz4_b = new iz4$b();
        iz4$c iz4_c2 = new iz4$c();
        iz4$b iz4_b2 = new iz4$b();
        for (int i = 0; i < p(); i++) {
            if (!n(i, iz4_c).equals(iz4Var.n(i, iz4_c2))) {
                return false;
            }
        }
        for (int i2 = 0; i2 < i(); i2++) {
            if (!g(i2, iz4_b, true).equals(iz4Var.g(i2, iz4_b2, true))) {
                return false;
            }
        }
        int iA = a(true);
        if (iA != iz4Var.a(true) || (iC = c(true)) != iz4Var.c(true)) {
            return false;
        }
        while (iA != iC) {
            int iE = e(iA, 0, true);
            if (iE != iz4Var.e(iA, 0, true)) {
                return false;
            }
            iA = iE;
        }
        return true;
    }

    public final iz4$b f(int i, iz4$b iz4_b) {
        return g(i, iz4_b, false);
    }

    public abstract iz4$b g(int i, iz4$b iz4_b, boolean z);

    public iz4$b h(Object obj, iz4$b iz4_b) {
        return g(b(obj), iz4_b, true);
    }

    public int hashCode() {
        iz4$c iz4_c = new iz4$c();
        iz4$b iz4_b = new iz4$b();
        int iP = 217 + p();
        for (int i = 0; i < p(); i++) {
            iP = (iP * 31) + n(i, iz4_c).hashCode();
        }
        int i2 = (iP * 31) + i();
        for (int i3 = 0; i3 < i(); i3++) {
            i2 = (i2 * 31) + g(i3, iz4_b, true).hashCode();
        }
        int iA = a(true);
        while (iA != -1) {
            i2 = (i2 * 31) + iA;
            iA = e(iA, 0, true);
        }
        return i2;
    }

    public abstract int i();

    public final Pair j(iz4$c iz4_c, iz4$b iz4_b, int i, long j) {
        return (Pair) fw3.n(k(iz4_c, iz4_b, i, j, 0L));
    }

    public final Pair k(iz4$c iz4_c, iz4$b iz4_b, int i, long j, long j2) {
        fw3.l(i, p());
        o(i, iz4_c, j2);
        if (j == -9223372036854775807L) {
            j = iz4_c.c();
            if (j == -9223372036854775807L) {
                return null;
            }
        }
        int i2 = iz4_c.n;
        f(i2, iz4_b);
        while (i2 < iz4_c.o && iz4_b.e != j) {
            int i3 = i2 + 1;
            if (f(i3, iz4_b).e > j) {
                break;
            }
            i2 = i3;
        }
        g(i2, iz4_b, true);
        long jMin = j - iz4_b.e;
        long j3 = iz4_b.d;
        if (j3 != -9223372036854775807L) {
            jMin = Math.min(jMin, j3 - 1);
        }
        return Pair.create(fw3.n(iz4_b.b), Long.valueOf(Math.max(0L, jMin)));
    }

    public int l(int i, int i2, boolean z) {
        if (i2 == 0) {
            if (i == a(z)) {
                return -1;
            }
            return i - 1;
        }
        if (i2 == 1) {
            return i;
        }
        if (i2 == 2) {
            return i == a(z) ? c(z) : i - 1;
        }
        mq5.a();
        return 0;
    }

    public abstract Object m(int i);

    public final iz4$c n(int i, iz4$c iz4_c) {
        return o(i, iz4_c, 0L);
    }

    public abstract iz4$c o(int i, iz4$c iz4_c, long j);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int i, iz4$b iz4_b, iz4$c iz4_c, int i2, boolean z) {
        return d(i, iz4_b, iz4_c, i2, z) == -1;
    }
}
