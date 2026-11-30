package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$m extends if2 {
    public static final if2$m a = new if2$m();

    @Override // defpackage.if2
    public void a(xf2 xf2Var, oe2$a oe2_a) {
        if (oe2_a.b != null) {
            he2.a("not support operation");
        } else {
            oe2_a.g = xf2Var.w1();
            oe2_a.h = true;
        }
    }

    @Override // defpackage.if2
    public void c(oe2$a oe2_a) {
        oe2$a oe2_a2 = oe2_a.b;
        oe2_a.g = oe2_a2 == null ? oe2_a.f : oe2_a2.f;
    }
}
