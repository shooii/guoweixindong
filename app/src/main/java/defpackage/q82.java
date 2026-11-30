package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q82 implements oi5 {
    public static oi5 e(float f, float f2, float f3, float f4) {
        return new rj(f, f2, f3, f4);
    }

    public static oi5 f(oi5 oi5Var) {
        return new rj(oi5Var.d(), oi5Var.a(), oi5Var.c(), oi5Var.b());
    }

    @Override // defpackage.oi5
    public abstract float a();

    @Override // defpackage.oi5
    public abstract float b();

    @Override // defpackage.oi5
    public abstract float c();

    @Override // defpackage.oi5
    public abstract float d();
}
