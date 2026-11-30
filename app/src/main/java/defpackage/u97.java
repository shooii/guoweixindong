package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class u97 {
    public static u97 a;

    public static synchronized u97 a() {
        u97 u97Var;
        u97Var = a;
        if (u97Var == null) {
            u97Var = new u97();
            a = u97Var;
        }
        return u97Var;
    }

    public static void b() {
        s97.a();
    }
}
