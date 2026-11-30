package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d75 {
    public static final d75 a = new d75();
    public static r60 b;

    public static final r60 a() {
        r60 r60Var = b;
        if (r60Var != null) {
            return r60Var;
        }
        nc2.f("cameraUseCaseAdapterProvider");
        return null;
    }

    public static final void b(r60 r60Var) {
        r60Var.getClass();
        b = r60Var;
    }

    public static final wv c(w40 w40Var, lf4 lf4Var, boolean z, t64 t64Var) {
        w40Var.getClass();
        lf4Var.getClass();
        if (b == null) {
            uk5.a("mCameraUseCaseAdapterProvider must be initialized first!");
            return null;
        }
        r60 r60VarA = a();
        String strG = w40Var.g();
        strG.getClass();
        q60 q60VarA = r60VarA.a(strG);
        q60VarA.l0(lf4Var.k());
        q60VarA.h0(lf4Var.b());
        q60VarA.k0(lf4Var.h());
        q60VarA.j0(lf4Var.e());
        List listJ = lf4Var.j();
        if (t64Var == null) {
            t64Var = t64$a.c(t64.b, lf4Var, w40Var, null, 2, null);
        }
        wv wvVarN0 = q60VarA.n0(listJ, t64Var, z);
        wvVarN0.getClass();
        return wvVarN0;
    }
}
