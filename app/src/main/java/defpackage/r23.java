package defpackage;

import com.google.common.collect.p;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r23 implements x61 {
    public final String a;
    public String f;
    public g25 g;
    public boolean j;
    public int l;
    public int m;
    public int o;
    public int p;
    public int t;
    public boolean v;
    public int e = 0;
    public final op3 b = new op3(new byte[15], 2);
    public final np3 c = new np3();
    public final op3 d = new op3();
    public s23$b q = new s23$b();
    public int r = -2147483647;
    public int s = -1;
    public long u = -1;
    public boolean k = true;
    public boolean n = true;
    public double h = -9.223372036854776E18d;
    public double i = -9.223372036854776E18d;

    public r23(String str) {
        this.a = str;
    }

    private boolean k(op3 op3Var) {
        int i = this.l;
        if ((i & 2) == 0) {
            op3Var.f0(op3Var.j());
            return false;
        }
        if ((i & 4) != 0) {
            return true;
        }
        while (op3Var.a() > 0) {
            int i2 = this.m << 8;
            this.m = i2;
            int iQ = i2 | op3Var.Q();
            this.m = iQ;
            if (s23.e(iQ)) {
                op3Var.f0(op3Var.g() - 3);
                this.m = 0;
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.x61
    public void a(op3 op3Var) throws rp3 {
        fw3.n(this.g);
        while (op3Var.a() > 0) {
            int i = this.e;
            if (i != 0) {
                if (i == 1) {
                    b(op3Var, this.b, false);
                    if (this.b.a() == 0) {
                        boolean zI = i();
                        op3 op3Var2 = this.b;
                        if (zI) {
                            op3Var2.f0(0);
                            g25 g25Var = this.g;
                            op3 op3Var3 = this.b;
                            g25Var.a(op3Var3, op3Var3.j());
                            this.b.b0(2);
                            this.d.b0(this.q.c);
                            this.n = true;
                            this.e = 2;
                        } else if (op3Var2.j() < 15) {
                            op3 op3Var4 = this.b;
                            op3Var4.e0(op3Var4.j() + 1);
                            this.n = false;
                        }
                    } else {
                        this.n = false;
                    }
                } else {
                    if (i != 2) {
                        mq5.a();
                        return;
                    }
                    if (j(this.q.a)) {
                        b(op3Var, this.d, true);
                    }
                    l(op3Var);
                    int i2 = this.o;
                    s23$b s23_b = this.q;
                    if (i2 == s23_b.c) {
                        int i3 = s23_b.a;
                        if (i3 == 1) {
                            h(new np3(this.d.f()));
                        } else if (i3 == 17) {
                            this.t = s23.f(new np3(this.d.f()));
                        } else if (i3 == 2) {
                            g();
                        }
                        this.e = 1;
                    }
                }
            } else if (k(op3Var)) {
                this.e = 1;
            }
        }
    }

    public final void b(op3 op3Var, op3 op3Var2, boolean z) {
        int iG = op3Var.g();
        int iMin = Math.min(op3Var.a(), op3Var2.a());
        op3Var.u(op3Var2.f(), op3Var2.g(), iMin);
        op3Var2.g0(iMin);
        if (z) {
            op3Var.f0(iG);
        }
    }

    @Override // defpackage.x61
    public void c() {
        this.e = 0;
        this.m = 0;
        this.b.b0(2);
        this.o = 0;
        this.p = 0;
        this.r = -2147483647;
        this.s = -1;
        this.t = 0;
        this.u = -1L;
        this.v = false;
        this.j = false;
        this.n = true;
        this.k = true;
        this.h = -9.223372036854776E18d;
        this.i = -9.223372036854776E18d;
    }

    @Override // defpackage.x61
    public void e(pd1 pd1Var, i45$d i45_d) {
        i45_d.a();
        this.f = i45_d.b();
        this.g = pd1Var.q(i45_d.c(), 1);
    }

    @Override // defpackage.x61
    public void f(long j, int i) {
        this.l = i;
        if (!this.k && (this.p != 0 || !this.n)) {
            this.j = true;
        }
        if (j != -9223372036854775807L) {
            if (this.j) {
                this.i = j;
            } else {
                this.h = j;
            }
        }
    }

    public final void g() {
        int i;
        if (this.v) {
            this.k = false;
            i = 1;
        } else {
            i = 0;
        }
        double d = (((double) (this.s - this.t)) * 1000000.0d) / ((double) this.r);
        long jRound = Math.round(this.h);
        if (this.j) {
            this.j = false;
            this.h = this.i;
        } else {
            this.h += d;
        }
        this.g.b(jRound, i, this.p, 0, null);
        this.v = false;
        this.t = 0;
        this.p = 0;
    }

    public final void h(np3 np3Var) throws rp3 {
        s23$c s23_cH = s23.h(np3Var);
        this.r = s23_cH.b;
        this.s = s23_cH.c;
        long j = this.u;
        long j2 = this.q.b;
        if (j != j2) {
            this.u = j2;
            int i = s23_cH.a;
            String strConcat = i != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i))) : "mhm1";
            byte[] bArr = s23_cH.d;
            this.g.g(new zr1$b().j0(this.f).W(this.a).y0("audio/mhm1").z0(this.r).U(strConcat).k0((bArr == null || bArr.length <= 0) ? null : p.of(f85.f, bArr)).P());
        }
        this.v = true;
    }

    public final boolean i() throws rp3 {
        int iJ = this.b.j();
        this.c.o(this.b.f(), iJ);
        boolean zG = s23.g(this.c, this.q);
        if (zG) {
            this.o = 0;
            this.p += this.q.c + iJ;
        }
        return zG;
    }

    public final boolean j(int i) {
        return i == 1 || i == 17;
    }

    public final void l(op3 op3Var) {
        int iMin = Math.min(op3Var.a(), this.q.c - this.o);
        this.g.a(op3Var, iMin);
        this.o += iMin;
    }

    @Override // defpackage.x61
    public void d(boolean z) {
    }
}
