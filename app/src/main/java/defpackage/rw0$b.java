package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rw0$b implements s95$a {
    public zr1 a;
    public final /* synthetic */ rw0 b;

    public rw0$b(rw0 rw0Var) {
        this.b = rw0Var;
    }

    public static /* synthetic */ void d(rw0$b rw0_b) {
        rw0.D(rw0_b.b).b();
    }

    public static /* synthetic */ void e(rw0$b rw0_b) {
        rw0.D(rw0_b.b).c();
    }

    public static /* synthetic */ void f(rw0$b rw0_b, ha5 ha5Var) {
        rw0.D(rw0_b.b).a(ha5Var);
    }

    @Override // defpackage.s95$a
    public void a(ha5 ha5Var) {
        this.a = new zr1$b().D0(ha5Var.a).h0(ha5Var.b).y0("video/raw").P();
        rw0.e(this.b).execute(new uw0(this, ha5Var));
    }

    @Override // defpackage.s95$a
    public void b() {
        rw0.e(this.b).execute(new tw0(this));
        ((ga5$b) rw0.C(this.b).remove()).b();
    }

    @Override // defpackage.s95$a
    public void c(long j, long j2, boolean z) {
        if (z && rw0.f(this.b) != null) {
            rw0.e(this.b).execute(new sw0(this));
        }
        zr1 zr1VarP = this.a;
        if (zr1VarP == null) {
            zr1VarP = new zr1$b().P();
        }
        rw0.B(this.b).h(j2, j, zr1VarP, null);
        ((ga5$b) rw0.C(this.b).remove()).a(j);
    }

    public /* synthetic */ rw0$b(rw0 rw0Var, rw0$a rw0_a) {
        this(rw0Var);
    }
}
