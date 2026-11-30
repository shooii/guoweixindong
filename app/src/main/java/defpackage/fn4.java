package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fn4 {
    public g25 b;
    public pd1 c;
    public al3 d;
    public long e;
    public long f;
    public long g;
    public int h;
    public int i;
    public long k;
    public boolean l;
    public boolean m;
    public final yk3 a = new yk3();
    public fn4$b j = new fn4$b();

    public final void a() {
        fw3.n(this.b);
        f85.h(this.c);
    }

    public long b(long j) {
        return (j * 1000000) / ((long) this.i);
    }

    public long c(long j) {
        return (((long) this.i) * j) / 1000000;
    }

    public void d(pd1 pd1Var, g25 g25Var) {
        this.c = pd1Var;
        this.b = g25Var;
        l(true);
    }

    public void e(long j) {
        this.g = j;
    }

    public abstract long f(op3 op3Var);

    public final int g(od1 od1Var, xv3 xv3Var) {
        a();
        int i = this.h;
        if (i == 0) {
            return j(od1Var);
        }
        if (i == 1) {
            od1Var.m((int) this.f);
            this.h = 2;
            return 0;
        }
        if (i == 2) {
            f85.h(this.d);
            return k(od1Var, xv3Var);
        }
        if (i == 3) {
            return -1;
        }
        mq5.a();
        return 0;
    }

    public final boolean h(od1 od1Var) {
        while (this.a.d(od1Var)) {
            this.k = od1Var.getPosition() - this.f;
            if (!i(this.a.c(), this.f, this.j)) {
                return true;
            }
            this.f = od1Var.getPosition();
        }
        this.h = 3;
        return false;
    }

    public abstract boolean i(op3 op3Var, long j, fn4$b fn4_b);

    public final int j(od1 od1Var) {
        if (!h(od1Var)) {
            return -1;
        }
        zr1 zr1Var = this.j.a;
        this.i = zr1Var.H;
        if (!this.m) {
            this.b.g(zr1Var);
            this.m = true;
        }
        al3 al3Var = this.j.b;
        if (al3Var != null) {
            this.d = al3Var;
        } else if (od1Var.c() == -1) {
            this.d = new fn4$c(null);
        } else {
            zk3 zk3VarB = this.a.b();
            this.d = new zt0(this, this.f, od1Var.c(), zk3VarB.h + zk3VarB.i, zk3VarB.c, (zk3VarB.b & 4) != 0);
        }
        this.h = 2;
        this.a.f();
        return 0;
    }

    public final int k(od1 od1Var, xv3 xv3Var) {
        long jA = this.d.a(od1Var);
        if (jA >= 0) {
            xv3Var.a = jA;
            return 1;
        }
        if (jA < -1) {
            e(-(jA + 2));
        }
        if (!this.l) {
            xd4 xd4Var = (xd4) fw3.n(this.d.b());
            this.c.j(xd4Var);
            this.b.e(xd4Var.h());
            this.l = true;
        }
        if (this.k <= 0 && !this.a.d(od1Var)) {
            this.h = 3;
            return -1;
        }
        this.k = 0L;
        op3 op3VarC = this.a.c();
        long jF = f(op3VarC);
        if (jF >= 0) {
            long j = this.g;
            if (j + jF >= this.e) {
                long jB = b(j);
                this.b.a(op3VarC, op3VarC.j());
                this.b.b(jB, 1, op3VarC.j(), 0, null);
                this.e = -1L;
            }
        }
        this.g += jF;
        return 0;
    }

    public void l(boolean z) {
        if (z) {
            this.j = new fn4$b();
            this.f = 0L;
            this.h = 0;
        } else {
            this.h = 1;
        }
        this.e = -1L;
        this.g = 0L;
    }

    public final void m(long j, long j2) {
        this.a.e();
        if (j == 0) {
            l(!this.l);
        } else if (this.h != 0) {
            this.e = c(j2);
            ((al3) f85.h(this.d)).c(this.e);
            this.h = 2;
        }
    }
}
