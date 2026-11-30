package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class j97 implements z77 {
    public gz3 a;
    public final gz3 b;
    public final m87 c;

    public j97(Context context, m87 m87Var) {
        this.c = m87Var;
        fv fvVar = fv.g;
        w35.f(context);
        r35 r35VarG = w35.c().g(fvVar);
        if (fvVar.a().contains(i81.b("json"))) {
            this.a = new kj2(new d97(r35VarG));
        }
        this.b = new kj2(new f97(r35VarG));
    }
}
