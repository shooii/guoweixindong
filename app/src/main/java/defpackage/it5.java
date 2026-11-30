package defpackage;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class it5 {
    public static final pa$g a;
    public static final pa$g b;
    public static final pa$a c;
    public static final pa$a d;
    public static final Scope e;
    public static final Scope f;
    public static final pa g;
    public static final pa h;

    static {
        pa$g pa_g = new pa$g();
        a = pa_g;
        pa$g pa_g2 = new pa$g();
        b = pa_g2;
        kr5 kr5Var = new kr5();
        c = kr5Var;
        xr5 xr5Var = new xr5();
        d = xr5Var;
        e = new Scope("profile");
        f = new Scope("email");
        g = new pa("SignIn.API", kr5Var, pa_g);
        h = new pa("SignIn.INTERNAL_API", xr5Var, pa_g2);
    }
}
