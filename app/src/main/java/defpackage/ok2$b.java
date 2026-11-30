package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ok2$b implements kw1 {
    public final /* synthetic */ ok2 a;
    public final /* synthetic */ z60 b;
    public final /* synthetic */ Context c;

    public ok2$b(ok2 ok2Var, z60 z60Var, Context context) {
        this.a = ok2Var;
        this.b = z60Var;
        this.c = context;
    }

    @Override // defpackage.kw1
    public void a(Throwable th) {
        th.getClass();
        this.a.A(false);
    }

    public void b(Void r2) {
        ok2.l(this.a, this.b);
        this.a.z(pk0.a(this.c));
    }

    @Override // defpackage.kw1
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        b((Void) obj);
    }
}
