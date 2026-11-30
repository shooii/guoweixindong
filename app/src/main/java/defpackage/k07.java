package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class k07 {
    public static i07 a;

    public static synchronized sz6 a(iz6 iz6Var) {
        i07 i07Var;
        try {
            i07Var = a;
            if (i07Var == null) {
                i07Var = new i07(null);
                a = i07Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (sz6) i07Var.b(iz6Var);
    }

    public static synchronized sz6 b(String str) {
        return a(iz6.d("vision-common").c());
    }
}
