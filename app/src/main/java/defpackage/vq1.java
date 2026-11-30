package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vq1 implements nd1 {
    public static final sd1 q = new uq1();
    public pd1 f;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public fh o;
    public ka5 p;
    public final op3 a = new op3(4);
    public final op3 b = new op3(9);
    public final op3 c = new op3(11);
    public final op3 d = new op3();
    public final td4 e = new td4();
    public int g = 1;

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new vq1()};
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        fw3.n(this.f);
        while (true) {
            int i = this.g;
            if (i != 1) {
                if (i == 2) {
                    n(od1Var);
                } else if (i != 3) {
                    if (i != 4) {
                        mq5.a();
                        return 0;
                    }
                    if (l(od1Var)) {
                        return 0;
                    }
                } else if (!m(od1Var)) {
                    return -1;
                }
            } else if (!k(od1Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        od1Var.o(this.a.f(), 0, 3);
        this.a.f0(0);
        if (this.a.T() != 4607062) {
            return false;
        }
        od1Var.o(this.a.f(), 0, 2);
        this.a.f0(0);
        if ((this.a.Y() & 250) != 0) {
            return false;
        }
        od1Var.o(this.a.f(), 0, 4);
        this.a.f0(0);
        int iZ = this.a.z();
        od1Var.g();
        od1Var.k(iZ);
        od1Var.o(this.a.f(), 0, 4);
        this.a.f0(0);
        return this.a.z() == 0;
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.f = pd1Var;
    }

    public final void h() {
        if (this.n) {
            return;
        }
        this.f.j(new xd4$b(-9223372036854775807L));
        this.n = true;
    }

    public final long i() {
        if (this.h) {
            return this.i + this.m;
        }
        if (this.e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.m;
    }

    public final op3 j(od1 od1Var) {
        int i = this.l;
        int iB = this.d.b();
        op3 op3Var = this.d;
        if (i > iB) {
            op3Var.d0(new byte[Math.max(op3Var.b() * 2, this.l)], 0);
        } else {
            op3Var.f0(0);
        }
        this.d.e0(this.l);
        od1Var.readFully(this.d.f(), 0, this.l);
        return this.d;
    }

    public final boolean k(od1 od1Var) {
        if (!od1Var.h(this.b.f(), 0, 9, true)) {
            return false;
        }
        this.b.f0(0);
        this.b.g0(4);
        int iQ = this.b.Q();
        boolean z = (iQ & 4) != 0;
        boolean z2 = (iQ & 1) != 0;
        if (z && this.o == null) {
            this.o = new fh(this.f.q(8, 1));
        }
        if (z2 && this.p == null) {
            this.p = new ka5(this.f.q(9, 2));
        }
        this.f.m();
        this.j = this.b.z() - 5;
        this.g = 2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    public final boolean l(od1 od1Var) {
        boolean zA;
        boolean z;
        long j;
        long jI = i();
        int i = this.k;
        if (i == 8 && this.o != null) {
            h();
            zA = this.o.a(j(od1Var), jI);
        } else {
            if (i != 9 || this.p == null) {
                if (i != 18 || this.n) {
                    od1Var.m(this.l);
                    zA = false;
                    z = false;
                } else {
                    zA = this.e.a(j(od1Var), jI);
                    long jD = this.e.d();
                    if (jD != -9223372036854775807L) {
                        this.f.j(new y82(this.e.e(), this.e.f(), jD));
                        this.n = true;
                    }
                }
                if (!this.h && zA) {
                    this.h = true;
                    if (this.e.d() == -9223372036854775807L) {
                        j = -this.m;
                    } else {
                        j = 0;
                    }
                    this.i = j;
                }
                this.j = 4;
                this.g = 2;
                return z;
            }
            h();
            zA = this.p.a(j(od1Var), jI);
        }
        z = true;
        if (!this.h) {
            this.h = true;
            if (this.e.d() == -9223372036854775807L) {
                j = -this.m;
            } else {
                j = 0;
            }
            this.i = j;
        }
        this.j = 4;
        this.g = 2;
        return z;
    }

    public final boolean m(od1 od1Var) {
        if (!od1Var.h(this.c.f(), 0, 11, true)) {
            return false;
        }
        this.c.f0(0);
        this.k = this.c.Q();
        this.l = this.c.T();
        this.m = this.c.T();
        this.m = (((long) (this.c.Q() << 24)) | this.m) * 1000;
        this.c.g0(3);
        this.g = 4;
        return true;
    }

    public final void n(od1 od1Var) {
        od1Var.m(this.j);
        this.j = 0;
        this.g = 3;
    }

    @Override // defpackage.nd1
    public void release() {
    }
}
