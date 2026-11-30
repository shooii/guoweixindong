package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class n62 extends u00 {
    public static final n62 c = new n62(new o62());
    public final o62 b;

    public n62(o62 o62Var) {
        this.b = o62Var;
    }

    @Override // defpackage.u00, defpackage.o70$b
    public void a(j75 j75Var, o70$a o70_a) {
        super.a(j75Var, o70_a);
        if (!(j75Var instanceof k62)) {
            xm5.a("config is not ImageCaptureConfig");
            return;
        }
        k62 k62Var = (k62) j75Var;
        k20$a k20_a = new k20$a();
        if (k62Var.m0()) {
            this.b.a(k62Var.f0(), k20_a);
        }
        o70_a.e(k20_a.c());
    }
}
