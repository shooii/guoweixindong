package defpackage;

import java.io.EOFException;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c23 implements nd1 {
    public static final sd1 w = new z13();
    public static final r52$a x = new a23();
    public final int a;
    public final long b;
    public final op3 c;
    public final q23$a d;
    public final ax1 e;
    public final t52 f;
    public final g25 g;
    public pd1 h;
    public g25 i;
    public g25 j;
    public int k;
    public wx2 l;
    public wx2 m;
    public long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public ae4 s;
    public boolean t;
    public boolean u;
    public long v;

    public c23(int i, long j) {
        this.a = (i & 2) != 0 ? i | 1 : i;
        this.b = j;
        this.c = new op3(10);
        this.d = new q23$a();
        this.e = new ax1();
        this.n = -9223372036854775807L;
        this.f = new t52();
        c21 c21Var = new c21();
        this.g = c21Var;
        this.j = c21Var;
        this.q = -1L;
    }

    public static /* synthetic */ boolean g(mx4 mx4Var) {
        return mx4Var.a.equals("TLEN");
    }

    public static /* synthetic */ nd1[] h() {
        return new nd1[]{new c23()};
    }

    public static /* synthetic */ boolean i(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    private void j() {
        fw3.n(this.i);
        f85.h(this.h);
    }

    public static long p(wx2 wx2Var) {
        mx4 mx4Var;
        if (wx2Var == null || (mx4Var = (mx4) wx2Var.h(mx4.class, new b23())) == null) {
            return -9223372036854775807L;
        }
        return f85.O0(Long.parseLong((String) mx4Var.d.get(0)));
    }

    public static int q(op3 op3Var, int i) {
        if (op3Var.j() >= i + 4) {
            op3Var.f0(i);
            int iZ = op3Var.z();
            if (iZ == 1483304551 || iZ == 1231971951) {
                return iZ;
            }
        }
        if (op3Var.j() < 40) {
            return 0;
        }
        op3Var.f0(36);
        return op3Var.z() == 1447187017 ? 1447187017 : 0;
    }

    public static boolean r(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    public static c03 s(wx2 wx2Var, long j) {
        b03 b03Var;
        if (wx2Var == null || (b03Var = (b03) wx2Var.g(b03.class)) == null) {
            return null;
        }
        return c03.i(j, b03Var, p(wx2Var));
    }

    private int x(od1 od1Var) {
        if (this.r == 0) {
            od1Var.g();
            if (v(od1Var)) {
                return -1;
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if (!r(iZ, this.k) || q23.j(iZ) == -1) {
                od1Var.m(1);
                this.k = 0;
                return 0;
            }
            this.d.a(iZ);
            if (this.n == -9223372036854775807L) {
                this.n = this.s.f(od1Var.getPosition());
                if (this.b != -9223372036854775807L) {
                    this.n += this.b - this.s.f(0L);
                }
            }
            this.r = this.d.c;
            long position = od1Var.getPosition();
            q23$a q23_a = this.d;
            this.q = position + ((long) q23_a.c);
            ae4 ae4Var = this.s;
            if (ae4Var instanceof z82) {
                z82 z82Var = (z82) ae4Var;
                z82Var.j(l(this.o + ((long) q23_a.g)), this.q);
                if (this.u && z82Var.i(this.v)) {
                    this.u = false;
                    this.j = this.i;
                }
            }
        }
        int iD = this.j.d(od1Var, this.r, true);
        if (iD == -1) {
            return -1;
        }
        int i = this.r - iD;
        this.r = i;
        if (i > 0) {
            return 0;
        }
        this.j.b(l(this.o), 1, this.d.c, 0, null);
        this.o += (long) this.d.g;
        this.r = 0;
        return 0;
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.k = 0;
        this.n = -9223372036854775807L;
        this.o = 0L;
        this.r = 0;
        this.q = -1L;
        this.v = j2;
        ae4 ae4Var = this.s;
        if (!(ae4Var instanceof z82) || ((z82) ae4Var).i(j2)) {
            return;
        }
        this.u = true;
        this.j = this.g;
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        j();
        int iW = w(od1Var);
        if (iW == -1 && (this.s instanceof z82)) {
            long jL = l(this.o);
            if (this.s.h() != jL) {
                ((z82) this.s).k(jL);
                this.h.j(this.s);
                this.i.e(this.s.h());
            }
        }
        return iW;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        return z(od1Var, true);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.h = pd1Var;
        g25 g25VarQ = pd1Var.q(0, 1);
        this.i = g25VarQ;
        this.j = g25VarQ;
        this.h.m();
    }

    public final ae4 k(od1 od1Var) {
        ae4 ae4VarT = t(od1Var);
        c03 c03VarS = s(this.l, od1Var.getPosition());
        if (this.t) {
            return new ae4$a();
        }
        if (c03VarS != null) {
            ae4VarT = c03VarS;
        } else if (ae4VarT == null) {
            ae4VarT = null;
        }
        if (ae4VarT == null) {
            ae4VarT = o(od1Var, (this.a & 2) != 0);
        }
        if ((this.a & 4) != 0 && !ae4VarT.e()) {
            ae4VarT = new z82(ae4VarT.h(), od1Var.getPosition(), ae4VarT.d());
        }
        if (y(ae4VarT) && ae4VarT.h() != -9223372036854775807L && (ae4VarT.d() != -1 || od1Var.c() != -1)) {
            long jA = ae4VarT.a() != -1 ? ae4VarT.a() : 0L;
            long jD = ae4VarT.d() != -1 ? ae4VarT.d() : od1Var.c();
            ae4VarT = new ri0(jD, jA, qc2.m(f85.a1(jD - jA, 8000000L, ae4VarT.h(), RoundingMode.HALF_UP)), -1, false);
        } else if (y(ae4VarT)) {
            ae4VarT = o(od1Var, (this.a & 2) != 0);
        }
        this.i.e(ae4VarT.h());
        return ae4VarT;
    }

    public final long l(long j) {
        return this.n + ((j * 1000000) / ((long) this.d.d));
    }

    public void m() {
        this.t = true;
    }

    public final ae4 n(long j, wh5 wh5Var, long j2) {
        long j3;
        long j4;
        long jA = wh5Var.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long j5 = wh5Var.c;
        if (j5 != -1) {
            long j6 = j + j5;
            j3 = j5 - ((long) wh5Var.a.c);
            j4 = j6;
        } else {
            if (j2 == -1) {
                return null;
            }
            j3 = (j2 - j) - ((long) wh5Var.a.c);
            j4 = j2;
        }
        long j7 = j3;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new ri0(j4, j + ((long) wh5Var.a.c), qc2.e(f85.a1(j7, 8000000L, jA, roundingMode)), qc2.e(cp2.b(j7, wh5Var.b, roundingMode)), false);
    }

    public final ae4 o(od1 od1Var, boolean z) {
        od1Var.o(this.c.f(), 0, 4);
        this.c.f0(0);
        this.d.a(this.c.z());
        return new ri0(od1Var.c(), od1Var.getPosition(), this.d, z);
    }

    public final ae4 t(od1 od1Var) {
        int i;
        int i2;
        op3 op3Var = new op3(this.d.c);
        od1Var.o(op3Var.f(), 0, this.d.c);
        q23$a q23_a = this.d;
        int i3 = 21;
        if ((q23_a.a & 1) != 0) {
            if (q23_a.e != 1) {
                i3 = 36;
            }
        } else if (q23_a.e == 1) {
            i3 = 13;
        }
        int iQ = q(op3Var, i3);
        if (iQ != 1231971951) {
            if (iQ == 1447187017) {
                o85 o85VarI = o85.i(od1Var.c(), od1Var.getPosition(), this.d, op3Var);
                od1Var.m(this.d.c);
                return o85VarI;
            }
            if (iQ != 1483304551) {
                od1Var.g();
                return null;
            }
        }
        wh5 wh5VarC = wh5.c(this.d, op3Var);
        if (!this.e.c() && (i = wh5VarC.e) != -1 && (i2 = wh5VarC.f) != -1) {
            ax1 ax1Var = this.e;
            ax1Var.a = i;
            ax1Var.b = i2;
        }
        this.m = wh5VarC.b();
        long position = od1Var.getPosition();
        if (od1Var.c() != -1 && wh5VarC.c != -1 && od1Var.c() != wh5VarC.c + position) {
            nn2.f("Mp3Extractor", "Data size mismatch between stream (" + od1Var.c() + ") and Xing frame (" + (wh5VarC.c + position) + "), using Xing value.");
        }
        od1Var.m(this.d.c);
        return iQ == 1483304551 ? xh5.i(wh5VarC, position) : n(position, wh5VarC, od1Var.c());
    }

    public final void u() {
        ae4 ae4Var = this.s;
        if ((ae4Var instanceof ri0) && ae4Var.e()) {
            long j = this.q;
            if (j == -1 || j == this.s.d()) {
                return;
            }
            this.s = ((ri0) this.s).l(this.q);
            ((pd1) fw3.n(this.h)).j(this.s);
            ((g25) fw3.n(this.i)).e(this.s.h());
        }
    }

    public final boolean v(od1 od1Var) {
        ae4 ae4Var = this.s;
        if (ae4Var != null) {
            long jD = ae4Var.d();
            if (jD != -1 && od1Var.j() > jD - 4) {
                return true;
            }
        }
        try {
            return !od1Var.e(this.c.f(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    public final int w(od1 od1Var) {
        if (this.k == 0) {
            try {
                z(od1Var, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.s == null) {
            ae4 ae4VarK = k(od1Var);
            this.s = ae4VarK;
            this.h.j(ae4VarK);
            wx2 wx2VarB = this.l;
            if (wx2VarB == null || (this.a & 8) != 0) {
                wx2VarB = this.m;
            } else {
                wx2 wx2Var = this.m;
                if (wx2Var != null) {
                    wx2VarB = wx2VarB.b(wx2Var);
                }
            }
            zr1$b zr1_bR0 = new zr1$b().W("audio/mpeg").y0(this.d.b).o0(4096).T(this.d.e).z0(this.d.d).d0(this.e.a).e0(this.e.b).r0(wx2VarB);
            if (this.s.g() != -2147483647) {
                zr1_bR0.S(this.s.g());
            }
            this.j.g(zr1_bR0.P());
            this.p = od1Var.getPosition();
        } else if (this.p != 0) {
            long position = od1Var.getPosition();
            long j = this.p;
            if (position < j) {
                od1Var.m((int) (j - position));
            }
        }
        return x(od1Var);
    }

    public final boolean y(ae4 ae4Var) {
        return (ae4Var.e() || (ae4Var instanceof ri0) || (this.a & 1) == 0) ? false : true;
    }

    public final boolean z(od1 od1Var, boolean z) throws EOFException {
        int iJ;
        int i;
        int iJ2;
        od1Var.g();
        if (od1Var.getPosition() == 0) {
            wx2 wx2VarA = this.f.a(od1Var, (this.a & 8) == 0 ? null : x, 131072);
            this.l = wx2VarA;
            if (wx2VarA != null) {
                this.e.e(wx2VarA);
            }
            iJ = (int) od1Var.j();
            if (!z) {
                od1Var.m(iJ);
            }
            i = 0;
        } else {
            iJ = 0;
            i = 0;
        }
        int i2 = i;
        int i3 = i2;
        while (true) {
            if (v(od1Var)) {
                if (i2 > 0) {
                    break;
                }
                u();
                xk5.a();
                return false;
            }
            this.c.f0(0);
            int iZ = this.c.z();
            if ((i == 0 || r(iZ, i)) && (iJ2 = q23.j(iZ)) != -1) {
                i2++;
                if (i2 != 1) {
                    if (i2 == 4) {
                        break;
                    }
                } else {
                    this.d.a(iZ);
                    i = iZ;
                }
                od1Var.k(iJ2 - 4);
            } else {
                int i4 = i3 + 1;
                if (i3 == 131072) {
                    if (z) {
                        return false;
                    }
                    u();
                    xk5.a();
                    return false;
                }
                if (z) {
                    od1Var.g();
                    od1Var.k(iJ + i4);
                } else {
                    od1Var.m(1);
                }
                i2 = 0;
                i3 = i4;
                i = 0;
            }
        }
        if (z) {
            od1Var.m(iJ + i3);
        } else {
            od1Var.g();
        }
        this.k = i;
        return true;
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public c23(int i) {
        this(i, -9223372036854775807L);
    }

    public c23() {
        this(0);
    }
}
