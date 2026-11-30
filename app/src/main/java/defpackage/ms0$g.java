package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ms0$g {
    public final zr1 a;
    public final zr1 b;
    public final int c;
    public final int d;
    public final lg$g e;
    public final mg f;

    public ms0$g(zr1 zr1Var, zr1 zr1Var2, int i, int i2, lg$g lg_g, mg mgVar) {
        this.a = zr1Var;
        this.b = zr1Var2;
        this.c = i;
        this.d = i2;
        this.e = lg_g;
        this.f = mgVar;
    }

    public static /* synthetic */ mg a(ms0$g ms0_g) {
        return ms0_g.f;
    }

    public static /* synthetic */ lg$g b(ms0$g ms0_g) {
        return ms0_g.e;
    }

    public static /* synthetic */ zr1 c(ms0$g ms0_g) {
        return ms0_g.a;
    }

    public static /* synthetic */ eh$a d(ms0$g ms0_g) {
        return ms0_g.m();
    }

    public static /* synthetic */ ms0$g e(ms0$g ms0_g, lg$g lg_g) {
        return ms0_g.o(lg_g);
    }

    public static /* synthetic */ boolean f(ms0$g ms0_g, ms0$g ms0_g2) {
        return ms0_g.n(ms0_g2);
    }

    public static /* synthetic */ boolean g(ms0$g ms0_g) {
        return ms0_g.r();
    }

    public static /* synthetic */ long h(ms0$g ms0_g, long j) {
        return ms0_g.q(j);
    }

    public static /* synthetic */ zr1 i(ms0$g ms0_g) {
        return ms0_g.b;
    }

    public static /* synthetic */ int j(ms0$g ms0_g) {
        return ms0_g.c;
    }

    public static /* synthetic */ int k(ms0$g ms0_g) {
        return ms0_g.d;
    }

    public static /* synthetic */ long l(ms0$g ms0_g, long j) {
        return ms0_g.p(j);
    }

    public final eh$a m() {
        lg$g lg_g = this.e;
        return new eh$a(lg_g.a, lg_g.b, lg_g.c, lg_g.d, lg_g.e, lg_g.f);
    }

    public final boolean n(ms0$g ms0_g) {
        return ms0_g.e.equals(this.e);
    }

    public final ms0$g o(lg$g lg_g) {
        return new ms0$g(this.a, this.b, this.c, this.d, lg_g, this.f);
    }

    public final long p(long j) {
        return f85.X0(j, this.e.b);
    }

    public final long q(long j) {
        return f85.X0(j, this.a.H);
    }

    public final boolean r() {
        return Objects.equals(this.a.o, "audio/raw");
    }

    public /* synthetic */ ms0$g(zr1 zr1Var, zr1 zr1Var2, int i, int i2, lg$g lg_g, mg mgVar, ms0$a ms0_a) {
        this(zr1Var, zr1Var2, i, i2, lg_g, mgVar);
    }
}
