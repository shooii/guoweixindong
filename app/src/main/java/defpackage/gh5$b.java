package defpackage;

import android.os.Build$VERSION;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class gh5$b {
    public final gh5$e a;

    public gh5$b() {
        if (Build$VERSION.SDK_INT >= 30) {
            this.a = new gh5$d();
        } else {
            this.a = new gh5$c();
        }
    }

    public gh5 a() {
        return this.a.b();
    }

    public gh5$b b(s92 s92Var) {
        this.a.d(s92Var);
        return this;
    }

    public gh5$b c(s92 s92Var) {
        this.a.f(s92Var);
        return this;
    }

    public gh5$b(gh5 gh5Var) {
        if (Build$VERSION.SDK_INT >= 30) {
            this.a = new gh5$d(gh5Var);
        } else {
            this.a = new gh5$c(gh5Var);
        }
    }
}
