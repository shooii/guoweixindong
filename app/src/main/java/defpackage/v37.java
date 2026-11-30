package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class v37 implements km3, xl3, ql3, f57 {
    public final Executor a;
    public final jr4 b;
    public final yd7 c;

    public v37(Executor executor, jr4 jr4Var, yd7 yd7Var) {
        this.a = executor;
        this.b = jr4Var;
        this.c = yd7Var;
    }

    public static /* bridge */ /* synthetic */ jr4 b(v37 v37Var) {
        return v37Var.b;
    }

    @Override // defpackage.f57
    public final void a(kw4 kw4Var) {
        this.a.execute(new l27(this, kw4Var));
    }

    @Override // defpackage.ql3
    public final void onCanceled() {
        this.c.p();
    }

    @Override // defpackage.xl3
    public final void onFailure(Exception exc) {
        this.c.n(exc);
    }

    @Override // defpackage.km3
    public final void onSuccess(Object obj) {
        this.c.o(obj);
    }
}
