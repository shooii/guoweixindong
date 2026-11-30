package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class af7 implements ie7 {
    public gz3 a;
    public final gz3 b;
    public final ke7 c;

    public af7(Context context, ke7 ke7Var) {
        this.c = ke7Var;
        fv fvVar = fv.g;
        w35.f(context);
        r35 r35VarG = w35.c().g(fvVar);
        if (fvVar.a().contains(i81.b("json"))) {
            this.a = new kj2(new xe7(r35VarG));
        }
        this.b = new kj2(new ye7(r35VarG));
    }

    public static j91 b(ke7 ke7Var, he7 he7Var) {
        int iA = ke7Var.a();
        return he7Var.zza() != 0 ? j91.d(he7Var.b(iA, false)) : j91.e(he7Var.b(iA, false));
    }

    @Override // defpackage.ie7
    public final void a(he7 he7Var) {
        if (this.c.a() != 0) {
            ((o35) this.b.get()).a(b(this.c, he7Var));
            return;
        }
        gz3 gz3Var = this.a;
        if (gz3Var != null) {
            ((o35) gz3Var.get()).a(b(this.c, he7Var));
        }
    }
}
