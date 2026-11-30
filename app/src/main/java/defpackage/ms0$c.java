package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ms0$c implements kg$a {
    public final lg$g a;
    public final /* synthetic */ ms0 b;

    public ms0$c(ms0 ms0Var, lg$g lg_g) {
        this.b = ms0Var;
        this.a = lg_g;
    }

    @Override // defpackage.kg$a
    public void a(long j) {
        if (this == ms0.E(this.b) && ms0.F(this.b) != null) {
            ms0.F(this.b).a(j);
        }
    }

    @Override // defpackage.kg$a
    public void b() {
        if (this == ms0.E(this.b) && ms0.F(this.b) != null && ms0.G(this.b)) {
            ms0.F(this.b).l();
        }
    }

    @Override // defpackage.kg$a
    public void c() {
        if (this == ms0.E(this.b) && ms0.H(this.b)) {
            ms0.I(this.b, true);
        }
    }

    @Override // defpackage.kg$a
    public void d() {
        ms0.M().getAndDecrement();
        if (ms0.F(this.b) != null) {
            eh$d eh_dF = ms0.F(this.b);
            lg$g lg_g = this.a;
            eh_dF.c(new eh$a(lg_g.a, lg_g.b, lg_g.c, lg_g.d, lg_g.e, lg_g.f));
        }
    }

    @Override // defpackage.kg$a
    public void e() {
        if (this == ms0.E(this.b) && ms0.F(this.b) != null) {
            ms0.F(this.b).i(ms0$g.b(ms0.J(this.b)).f, f85.r1(ms0$g.k(ms0.J(this.b)) != -1 ? f85.X0(ms0$g.b(ms0.J(this.b)).f / ms0$g.k(ms0.J(this.b)), ((kg) fw3.n(ms0.K(this.b))).j()) : -9223372036854775807L), SystemClock.elapsedRealtime() - ms0.L(this.b));
        }
    }

    public /* synthetic */ ms0$c(ms0 ms0Var, lg$g lg_g, ms0$a ms0_a) {
        this(ms0Var, lg_g);
    }
}
