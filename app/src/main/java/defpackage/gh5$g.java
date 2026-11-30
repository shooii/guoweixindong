package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$g extends gh5$f {
    public s92 m;

    public gh5$g(gh5 gh5Var, gh5$g gh5_g) {
        super(gh5Var, gh5_g);
        this.m = null;
        this.m = gh5_g.m;
    }

    @Override // defpackage.gh5$k
    public gh5 b() {
        return gh5.t(this.c.consumeStableInsets());
    }

    @Override // defpackage.gh5$k
    public gh5 c() {
        return gh5.t(this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.gh5$k
    public final s92 i() {
        s92 s92Var = this.m;
        if (s92Var != null) {
            return s92Var;
        }
        s92 s92VarB = s92.b(this.c.getStableInsetLeft(), this.c.getStableInsetTop(), this.c.getStableInsetRight(), this.c.getStableInsetBottom());
        this.m = s92VarB;
        return s92VarB;
    }

    @Override // defpackage.gh5$k
    public boolean n() {
        return this.c.isConsumed();
    }

    public gh5$g(gh5 gh5Var, WindowInsets windowInsets) {
        super(gh5Var, windowInsets);
        this.m = null;
    }
}
