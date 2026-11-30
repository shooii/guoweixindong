package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class e07 implements ez6 {
    public gz3 a;
    public final gz3 b;
    public final iz6 c;

    public e07(Context context, iz6 iz6Var) {
        this.c = iz6Var;
        fv fvVar = fv.g;
        w35.f(context);
        r35 r35VarG = w35.c().g(fvVar);
        if (fvVar.a().contains(i81.b("json"))) {
            this.a = new kj2(new yz6(r35VarG));
        }
        this.b = new kj2(new a07(r35VarG));
    }

    public static j91 b(iz6 iz6Var, cz6 cz6Var) {
        return j91.e(cz6Var.b(iz6Var.a(), false));
    }

    @Override // defpackage.ez6
    public final void a(cz6 cz6Var) {
        if (this.c.a() != 0) {
            ((o35) this.b.get()).a(b(this.c, cz6Var));
            return;
        }
        gz3 gz3Var = this.a;
        if (gz3Var != null) {
            ((o35) gz3Var.get()).a(b(this.c, cz6Var));
        }
    }
}
