package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l42 implements h03 {
    public static final cn3 b = cn3.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);
    public final f03 a;

    public l42(f03 f03Var) {
        this.a = f03Var;
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ boolean a(Object obj) {
        return d((dy1) obj);
    }

    @Override // defpackage.h03
    public /* bridge */ /* synthetic */ h03$a b(Object obj, int i, int i2, jn3 jn3Var) {
        return c((dy1) obj, i, i2, jn3Var);
    }

    public h03$a c(dy1 dy1Var, int i, int i2, jn3 jn3Var) {
        f03 f03Var = this.a;
        if (f03Var != null) {
            dy1 dy1Var2 = (dy1) f03Var.a(dy1Var, 0, 0);
            if (dy1Var2 == null) {
                this.a.b(dy1Var, 0, 0, dy1Var);
            } else {
                dy1Var = dy1Var2;
            }
        }
        return new h03$a(dy1Var, new v42(dy1Var, ((Integer) jn3Var.c(b)).intValue()));
    }

    public boolean d(dy1 dy1Var) {
        return true;
    }
}
