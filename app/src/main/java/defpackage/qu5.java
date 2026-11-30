package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qu5 extends jy1 implements xw4 {
    public static final pa$g k;
    public static final pa$a l;
    public static final pa m;

    static {
        pa$g pa_g = new pa$g();
        k = pa_g;
        nu5 nu5Var = new nu5();
        l = nu5Var;
        m = new pa("ClientTelemetry.API", nu5Var, pa_g);
    }

    public qu5(Context context, yw4 yw4Var) {
        super(context, m, yw4Var, jy1$a.c);
    }

    @Override // defpackage.xw4
    public final kw4 a(vw4 vw4Var) {
        lw4$a lw4_aA = lw4.a();
        lw4_aA.d(qt5.a);
        lw4_aA.c(false);
        lw4_aA.b(new ku5(vw4Var));
        return e(lw4_aA.a());
    }
}
