package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z84 {
    public static z84 b;
    public static final a94 c = new a94(0, false, false, 0, 0);
    public a94 a;

    public static synchronized z84 b() {
        z84 z84Var;
        z84Var = b;
        if (z84Var == null) {
            z84Var = new z84();
            b = z84Var;
        }
        return z84Var;
    }

    public a94 a() {
        return this.a;
    }

    public final synchronized void c(a94 a94Var) {
        try {
            if (a94Var == null) {
                this.a = c;
                return;
            }
            a94 a94Var2 = this.a;
            if (a94Var2 == null || a94Var2.e() < a94Var.e()) {
                this.a = a94Var;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
