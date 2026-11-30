package defpackage;

import android.view.WindowInsets;
import android.view.WindowInsets$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$c extends gh5$e {
    public final WindowInsets$Builder c;

    public gh5$c(gh5 gh5Var) {
        super(gh5Var);
        WindowInsets windowInsetsS = gh5Var.s();
        this.c = windowInsetsS != null ? new WindowInsets$Builder(windowInsetsS) : new WindowInsets$Builder();
    }

    @Override // defpackage.gh5$e
    public gh5 b() {
        a();
        gh5 gh5VarT = gh5.t(this.c.build());
        gh5VarT.p(this.b);
        return gh5VarT;
    }

    @Override // defpackage.gh5$e
    public void c(s92 s92Var) {
        this.c.setMandatorySystemGestureInsets(s92Var.e());
    }

    @Override // defpackage.gh5$e
    public void d(s92 s92Var) {
        this.c.setStableInsets(s92Var.e());
    }

    @Override // defpackage.gh5$e
    public void e(s92 s92Var) {
        this.c.setSystemGestureInsets(s92Var.e());
    }

    @Override // defpackage.gh5$e
    public void f(s92 s92Var) {
        this.c.setSystemWindowInsets(s92Var.e());
    }

    @Override // defpackage.gh5$e
    public void g(s92 s92Var) {
        this.c.setTappableElementInsets(s92Var.e());
    }

    public gh5$c() {
        this.c = new WindowInsets$Builder();
    }
}
