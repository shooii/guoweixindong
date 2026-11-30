package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q0 extends iz4 {
    public final int e;
    public final kh4 f;
    public final boolean g;

    public q0(boolean z, kh4 kh4Var) {
        this.g = z;
        this.f = kh4Var;
        this.e = kh4Var.c();
    }

    public static Object v(Object obj) {
        return ((Pair) obj).second;
    }

    public static Object w(Object obj) {
        return ((Pair) obj).first;
    }

    public static Object y(Object obj, Object obj2) {
        return Pair.create(obj, obj2);
    }

    public abstract int A(int i);

    public final int B(int i, boolean z) {
        if (z) {
            return this.f.b(i);
        }
        if (i < this.e - 1) {
            return i + 1;
        }
        return -1;
    }

    public final int C(int i, boolean z) {
        if (z) {
            return this.f.a(i);
        }
        if (i > 0) {
            return i - 1;
        }
        return -1;
    }

    public abstract iz4 D(int i);

    @Override // defpackage.iz4
    public int a(boolean z) {
        if (this.e == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int iG = z ? this.f.g() : 0;
        while (D(iG).q()) {
            iG = B(iG, z);
            if (iG == -1) {
                return -1;
            }
        }
        return A(iG) + D(iG).a(z);
    }

    @Override // defpackage.iz4
    public final int b(Object obj) {
        int iB;
        if (!(obj instanceof Pair)) {
            return -1;
        }
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        if (iS == -1 || (iB = D(iS).b(objV)) == -1) {
            return -1;
        }
        return z(iS) + iB;
    }

    @Override // defpackage.iz4
    public int c(boolean z) {
        int i = this.e;
        if (i == 0) {
            return -1;
        }
        if (this.g) {
            z = false;
        }
        int iD = z ? this.f.d() : i - 1;
        while (D(iD).q()) {
            iD = C(iD, z);
            if (iD == -1) {
                return -1;
            }
        }
        return A(iD) + D(iD).c(z);
    }

    @Override // defpackage.iz4
    public int e(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iE = D(iU).e(i - iA, i2 != 2 ? i2 : 0, z);
        if (iE != -1) {
            return iA + iE;
        }
        int iB = B(iU, z);
        while (iB != -1 && D(iB).q()) {
            iB = B(iB, z);
        }
        if (iB != -1) {
            return A(iB) + D(iB).a(z);
        }
        if (i2 == 2) {
            return a(z);
        }
        return -1;
    }

    @Override // defpackage.iz4
    public final iz4$b g(int i, iz4$b iz4_b, boolean z) {
        int iT = t(i);
        int iA = A(iT);
        D(iT).g(i - z(iT), iz4_b, z);
        iz4_b.c += iA;
        if (z) {
            iz4_b.b = y(x(iT), fw3.n(iz4_b.b));
        }
        return iz4_b;
    }

    @Override // defpackage.iz4
    public final iz4$b h(Object obj, iz4$b iz4_b) {
        Object objW = w(obj);
        Object objV = v(obj);
        int iS = s(objW);
        int iA = A(iS);
        D(iS).h(objV, iz4_b);
        iz4_b.c += iA;
        iz4_b.b = obj;
        return iz4_b;
    }

    @Override // defpackage.iz4
    public int l(int i, int i2, boolean z) {
        if (this.g) {
            if (i2 == 1) {
                i2 = 2;
            }
            z = false;
        }
        int iU = u(i);
        int iA = A(iU);
        int iL = D(iU).l(i - iA, i2 != 2 ? i2 : 0, z);
        if (iL != -1) {
            return iA + iL;
        }
        int iC = C(iU, z);
        while (iC != -1 && D(iC).q()) {
            iC = C(iC, z);
        }
        if (iC != -1) {
            return A(iC) + D(iC).c(z);
        }
        if (i2 == 2) {
            return c(z);
        }
        return -1;
    }

    @Override // defpackage.iz4
    public final Object m(int i) {
        int iT = t(i);
        return y(x(iT), D(iT).m(i - z(iT)));
    }

    @Override // defpackage.iz4
    public final iz4$c o(int i, iz4$c iz4_c, long j) {
        int iU = u(i);
        int iA = A(iU);
        int iZ = z(iU);
        D(iU).o(i - iA, iz4_c, j);
        Object objX = x(iU);
        if (!iz4$c.q.equals(iz4_c.a)) {
            objX = y(objX, iz4_c.a);
        }
        iz4_c.a = objX;
        iz4_c.n += iZ;
        iz4_c.o += iZ;
        return iz4_c;
    }

    public abstract int s(Object obj);

    public abstract int t(int i);

    public abstract int u(int i);

    public abstract Object x(int i);

    public abstract int z(int i);
}
