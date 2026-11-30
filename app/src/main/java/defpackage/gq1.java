package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gq1 implements nd1 {
    public static final sd1 o = new fq1();
    public final byte[] a;
    public final op3 b;
    public final boolean c;
    public final hq1$a d;
    public pd1 e;
    public g25 f;
    public int g;
    public wx2 h;
    public lq1 i;
    public int j;
    public int k;
    public eq1 l;
    public int m;
    public long n;

    public gq1(int i) {
        this.a = new byte[42];
        this.b = new op3(new byte[32768], 0);
        this.c = (i & 1) != 0;
        this.d = new hq1$a();
        this.g = 0;
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new gq1()};
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 0;
        } else {
            eq1 eq1Var = this.l;
            if (eq1Var != null) {
                eq1Var.h(j2);
            }
        }
        this.n = j2 != 0 ? -1L : 0L;
        this.m = 0;
        this.b.b0(0);
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        int i = this.g;
        if (i == 0) {
            n(od1Var);
            return 0;
        }
        if (i == 1) {
            k(od1Var);
            return 0;
        }
        if (i == 2) {
            p(od1Var);
            return 0;
        }
        if (i == 3) {
            o(od1Var);
            return 0;
        }
        if (i == 4) {
            i(od1Var);
            return 0;
        }
        if (i == 5) {
            return m(od1Var, xv3Var);
        }
        mq5.a();
        return 0;
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        iq1.c(od1Var, false);
        return iq1.a(od1Var);
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.e = pd1Var;
        this.f = pd1Var.q(0, 1);
        pd1Var.m();
    }

    public final long h(op3 op3Var, boolean z) {
        boolean zD;
        fw3.n(this.i);
        int iG = op3Var.g();
        while (iG <= op3Var.j() - 16) {
            op3Var.f0(iG);
            if (hq1.d(op3Var, this.i, this.k, this.d)) {
                op3Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        if (!z) {
            op3Var.f0(iG);
            return -1L;
        }
        while (iG <= op3Var.j() - this.j) {
            op3Var.f0(iG);
            try {
                zD = hq1.d(op3Var, this.i, this.k, this.d);
            } catch (IndexOutOfBoundsException unused) {
                zD = false;
            }
            if (op3Var.g() <= op3Var.j() ? zD : false) {
                op3Var.f0(iG);
                return this.d.a;
            }
            iG++;
        }
        op3Var.f0(op3Var.j());
        return -1L;
    }

    public final void i(od1 od1Var) {
        this.k = iq1.b(od1Var);
        ((pd1) f85.h(this.e)).j(j(od1Var.getPosition(), od1Var.c()));
        this.g = 5;
    }

    public final xd4 j(long j, long j2) {
        fw3.n(this.i);
        lq1 lq1Var = this.i;
        lq1$a lq1_a = lq1Var.k;
        if (lq1_a != null && lq1_a.a.length > 0) {
            return new kq1(lq1Var, j);
        }
        if (j2 == -1 || lq1Var.j <= 0) {
            return new xd4$b(lq1Var.f());
        }
        eq1 eq1Var = new eq1(lq1Var, this.k, j, j2);
        this.l = eq1Var;
        return eq1Var.b();
    }

    public final void k(od1 od1Var) {
        byte[] bArr = this.a;
        od1Var.o(bArr, 0, bArr.length);
        od1Var.g();
        this.g = 2;
    }

    public final void l() {
        ((g25) f85.h(this.f)).b((this.n * 1000000) / ((long) ((lq1) f85.h(this.i)).e), 1, this.m, 0, null);
    }

    public final int m(od1 od1Var, xv3 xv3Var) {
        boolean z;
        fw3.n(this.f);
        fw3.n(this.i);
        eq1 eq1Var = this.l;
        if (eq1Var != null && eq1Var.d()) {
            return this.l.c(od1Var, xv3Var);
        }
        if (this.n == -1) {
            this.n = hq1.j(od1Var, this.i);
            return 0;
        }
        int iJ = this.b.j();
        if (iJ < 32768) {
            int i = od1Var.read(this.b.f(), iJ, 32768 - iJ);
            z = i == -1;
            op3 op3Var = this.b;
            if (!z) {
                op3Var.e0(iJ + i);
            } else if (op3Var.a() == 0) {
                l();
                return -1;
            }
        } else {
            z = false;
        }
        int iG = this.b.g();
        int i2 = this.m;
        int i3 = this.j;
        if (i2 < i3) {
            op3 op3Var2 = this.b;
            op3Var2.g0(Math.min(i3 - i2, op3Var2.a()));
        }
        long jH = h(this.b, z);
        int iG2 = this.b.g() - iG;
        this.b.f0(iG);
        this.f.a(this.b, iG2);
        this.m += iG2;
        if (jH != -1) {
            l();
            this.m = 0;
            this.n = jH;
        }
        int length = this.b.f().length - this.b.j();
        if (this.b.a() < 16 && length < 16) {
            int iA = this.b.a();
            System.arraycopy(this.b.f(), this.b.g(), this.b.f(), 0, iA);
            this.b.f0(0);
            this.b.e0(iA);
        }
        return 0;
    }

    public final void n(od1 od1Var) {
        this.h = iq1.d(od1Var, !this.c);
        this.g = 1;
    }

    public final void o(od1 od1Var) {
        iq1$a iq1_a = new iq1$a(this.i);
        boolean zE = false;
        while (!zE) {
            zE = iq1.e(od1Var, iq1_a);
            this.i = (lq1) f85.h(iq1_a.a);
        }
        fw3.n(this.i);
        this.j = Math.max(this.i.c, 6);
        ((g25) f85.h(this.f)).g(this.i.g(this.a, this.h).b().W("audio/flac").P());
        ((g25) f85.h(this.f)).e(this.i.f());
        this.g = 4;
    }

    public final void p(od1 od1Var) throws rp3 {
        iq1.i(od1Var);
        this.g = 3;
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public gq1() {
        this(0);
    }
}
