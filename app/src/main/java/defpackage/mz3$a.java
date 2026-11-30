package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mz3$a {
    public final x61 a;
    public final pz4 b;
    public final np3 c = new np3(new byte[64]);
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public long h;

    public mz3$a(x61 x61Var, pz4 pz4Var) {
        this.a = x61Var;
        this.b = pz4Var;
    }

    public void a(op3 op3Var) {
        op3Var.u(this.c.a, 0, 3);
        this.c.p(0);
        b();
        op3Var.u(this.c.a, 0, this.g);
        this.c.p(0);
        c();
        this.a.f(this.h, 4);
        this.a.a(op3Var);
        this.a.d(false);
    }

    public final void b() {
        this.c.r(8);
        this.d = this.c.g();
        this.e = this.c.g();
        this.c.r(6);
        this.g = this.c.h(8);
    }

    public final void c() {
        this.h = 0L;
        if (this.d) {
            this.c.r(4);
            long jH = ((long) this.c.h(3)) << 30;
            this.c.r(1);
            long jH2 = jH | ((long) (this.c.h(15) << 15));
            this.c.r(1);
            long jH3 = jH2 | ((long) this.c.h(15));
            this.c.r(1);
            if (!this.f && this.e) {
                this.c.r(4);
                long jH4 = ((long) this.c.h(3)) << 30;
                this.c.r(1);
                long jH5 = jH4 | ((long) (this.c.h(15) << 15));
                this.c.r(1);
                long jH6 = jH5 | ((long) this.c.h(15));
                this.c.r(1);
                this.b.b(jH6);
                this.f = true;
            }
            this.h = this.b.b(jH3);
        }
    }

    public void d() {
        this.f = false;
        this.a.c();
    }
}
