package defpackage;

import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5$i extends gh5$h {
    public s92 n;
    public s92 o;
    public s92 p;

    public gh5$i(gh5 gh5Var, WindowInsets windowInsets) {
        super(gh5Var, windowInsets);
        this.n = null;
        this.o = null;
        this.p = null;
    }

    @Override // defpackage.gh5$k
    public s92 h() {
        s92 s92Var = this.o;
        if (s92Var != null) {
            return s92Var;
        }
        s92 s92VarD = s92.d(this.c.getMandatorySystemGestureInsets());
        this.o = s92VarD;
        return s92VarD;
    }

    @Override // defpackage.gh5$k
    public s92 j() {
        s92 s92Var = this.n;
        if (s92Var != null) {
            return s92Var;
        }
        s92 s92VarD = s92.d(this.c.getSystemGestureInsets());
        this.n = s92VarD;
        return s92VarD;
    }

    @Override // defpackage.gh5$k
    public s92 l() {
        s92 s92Var = this.p;
        if (s92Var != null) {
            return s92Var;
        }
        s92 s92VarD = s92.d(this.c.getTappableElementInsets());
        this.p = s92VarD;
        return s92VarD;
    }

    @Override // defpackage.gh5$f, defpackage.gh5$k
    public gh5 m(int i, int i2, int i3, int i4) {
        return gh5.t(this.c.inset(i, i2, i3, i4));
    }

    public gh5$i(gh5 gh5Var, gh5$i gh5_i) {
        super(gh5Var, gh5_i);
        this.n = null;
        this.o = null;
        this.p = null;
    }
}
