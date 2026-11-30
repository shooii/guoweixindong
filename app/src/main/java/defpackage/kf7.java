package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class kf7 {
    public static cf7 a;

    public static synchronized se7 a(ke7 ke7Var) {
        cf7 cf7Var;
        try {
            cf7Var = a;
            if (cf7Var == null) {
                cf7Var = new cf7(null);
                a = cf7Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (se7) cf7Var.b(ke7Var);
    }

    public static synchronized se7 b(String str) {
        return a(ke7.d(str).c());
    }
}
