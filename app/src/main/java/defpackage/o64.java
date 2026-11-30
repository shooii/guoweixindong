package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class o64 {
    public static n64 a(n64 n64Var, n64 n64Var2) {
        if (n64Var2 == null) {
            return n64Var;
        }
        if (n64Var == null) {
            return n64Var2;
        }
        n64$a n64_aB = n64$a.b(n64Var);
        if (n64Var2.b() != null) {
            n64_aB.d(n64Var2.b());
        }
        if (n64Var2.d() != null) {
            n64_aB.e(n64Var2.d());
        }
        n64Var2.c();
        if (n64Var2.a() != 0) {
            n64_aB.c(n64Var2.a());
        }
        return n64_aB.a();
    }
}
