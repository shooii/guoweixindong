package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class p97 {
    public static n97 a;

    public static synchronized w87 a(m87 m87Var) {
        n97 n97Var;
        try {
            n97Var = a;
            if (n97Var == null) {
                n97Var = new n97(null);
                a = n97Var;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (w87) n97Var.b(m87Var);
    }

    public static synchronized w87 b(String str) {
        return a(m87.d("common").c());
    }
}
