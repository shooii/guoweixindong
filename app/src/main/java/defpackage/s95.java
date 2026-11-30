package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s95 {
    public final s95$a a;
    public final o95 b;
    public final p95 g;
    public long l;
    public final o95$a c = new o95$a();
    public final hz4 d = new hz4();
    public final hz4 e = new hz4();
    public final zo2 f = new zo2();
    public long h = -9223372036854775807L;
    public ha5 k = ha5.e;
    public long i = -9223372036854775807L;
    public long j = -9223372036854775807L;

    public s95(s95$a s95_a, o95 o95Var, p95 p95Var) {
        this.a = s95_a;
        this.b = o95Var;
        this.g = p95Var;
    }

    public static Object c(hz4 hz4Var) {
        fw3.d(hz4Var.l() > 0);
        while (hz4Var.l() > 1) {
            hz4Var.i();
        }
        return fw3.n(hz4Var.i());
    }

    public final void a() {
        this.f.f();
        this.a.b();
    }

    public void b() {
        this.f.b();
        this.h = -9223372036854775807L;
        this.i = -9223372036854775807L;
        this.j = -9223372036854775807L;
        if (this.e.l() > 0) {
            this.l = ((Long) c(this.e)).longValue();
        }
        if (this.d.l() > 0) {
            this.d.a(0L, (ha5) c(this.d));
        }
    }

    public boolean d() {
        long j = this.j;
        return j != -9223372036854775807L && this.i == j;
    }

    public final boolean e(long j) {
        Long l = (Long) this.e.j(j);
        if (l == null || l.longValue() == this.l) {
            return false;
        }
        this.l = l.longValue();
        return true;
    }

    public final boolean f(long j) {
        ha5 ha5Var = (ha5) this.d.j(j);
        if (ha5Var == null || ha5Var.equals(ha5.e) || ha5Var.equals(this.k)) {
            return false;
        }
        this.k = ha5Var;
        return true;
    }

    public void g(long j) {
        this.f.a(j);
        this.h = j;
        this.j = -9223372036854775807L;
    }

    public void h(int i, long j) {
        if (this.f.e()) {
            this.b.j(i);
            this.l = j;
        } else {
            hz4 hz4Var = this.e;
            long j2 = this.h;
            hz4Var.a(j2 == -9223372036854775807L ? -4611686018427387904L : j2 + 1, Long.valueOf(j));
        }
    }

    public void i(int i, int i2) {
        hz4 hz4Var = this.d;
        long j = this.h;
        hz4Var.a(j == -9223372036854775807L ? 0L : j + 1, new ha5(i, i2));
    }

    public void j(long j, long j2) {
        while (!this.f.e()) {
            long jD = this.f.d();
            if (e(jD)) {
                this.b.j(2);
            }
            int iC = this.b.c(jD, j, j2, this.l, false, false, this.c);
            if (iC != 5 && iC != 4) {
                this.g.b(jD, this.c.f());
            }
            if (iC == 0 || iC == 1) {
                this.i = jD;
                k(iC == 0);
            } else if (iC == 2 || iC == 3) {
                this.i = jD;
                a();
            } else {
                if (iC != 4) {
                    if (iC == 5) {
                        return;
                    }
                    uk5.a(String.valueOf(iC));
                    return;
                }
                this.i = jD;
            }
        }
    }

    public final void k(boolean z) {
        long jF = this.f.f();
        if (f(jF)) {
            this.a.a(this.k);
        }
        this.a.c(z ? jc0.a.nanoTime() : this.c.g(), jF, this.b.g());
    }

    public void l() {
        long j = this.h;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            this.h = Long.MIN_VALUE;
            this.i = Long.MIN_VALUE;
        }
        this.j = j;
    }
}
