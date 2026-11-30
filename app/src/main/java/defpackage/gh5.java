package defpackage;

import android.os.Build$VERSION;
import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gh5 {
    public static final gh5 b;
    public final gh5$k a;

    static {
        if (Build$VERSION.SDK_INT >= 30) {
            b = gh5$j.q;
        } else {
            b = gh5$k.b;
        }
    }

    public gh5(gh5 gh5Var) {
        if (gh5Var == null) {
            this.a = new gh5$k(this);
            return;
        }
        gh5$k gh5_k = gh5Var.a;
        if (Build$VERSION.SDK_INT >= 30 && (gh5_k instanceof gh5$j)) {
            this.a = new gh5$j(this, (gh5$j) gh5_k);
        } else if (gh5_k instanceof gh5$i) {
            this.a = new gh5$i(this, (gh5$i) gh5_k);
        } else if (gh5_k instanceof gh5$h) {
            this.a = new gh5$h(this, (gh5$h) gh5_k);
        } else if (gh5_k instanceof gh5$g) {
            this.a = new gh5$g(this, (gh5$g) gh5_k);
        } else if (gh5_k instanceof gh5$f) {
            this.a = new gh5$f(this, (gh5$f) gh5_k);
        } else {
            this.a = new gh5$k(this);
        }
        gh5_k.e(this);
    }

    public static s92 m(s92 s92Var, int i, int i2, int i3, int i4) {
        int iMax = Math.max(0, s92Var.a - i);
        int iMax2 = Math.max(0, s92Var.b - i2);
        int iMax3 = Math.max(0, s92Var.c - i3);
        int iMax4 = Math.max(0, s92Var.d - i4);
        return (iMax == i && iMax2 == i2 && iMax3 == i3 && iMax4 == i4) ? s92Var : s92.b(iMax, iMax2, iMax3, iMax4);
    }

    public static gh5 t(WindowInsets windowInsets) {
        return u(windowInsets, null);
    }

    public static gh5 u(WindowInsets windowInsets, View view) {
        gh5 gh5Var = new gh5((WindowInsets) hw3.g(windowInsets));
        if (view != null && view.isAttachedToWindow()) {
            gh5Var.r(va5.D(view));
            gh5Var.d(view.getRootView());
        }
        return gh5Var;
    }

    public gh5 a() {
        return this.a.a();
    }

    public gh5 b() {
        return this.a.b();
    }

    public gh5 c() {
        return this.a.c();
    }

    public void d(View view) {
        this.a.d(view);
    }

    public n21 e() {
        return this.a.f();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gh5) {
            return di3.a(this.a, ((gh5) obj).a);
        }
        return false;
    }

    public s92 f(int i) {
        return this.a.g(i);
    }

    public s92 g() {
        return this.a.i();
    }

    public int h() {
        return this.a.k().d;
    }

    public int hashCode() {
        gh5$k gh5_k = this.a;
        if (gh5_k == null) {
            return 0;
        }
        return gh5_k.hashCode();
    }

    public int i() {
        return this.a.k().a;
    }

    public int j() {
        return this.a.k().c;
    }

    public int k() {
        return this.a.k().b;
    }

    public gh5 l(int i, int i2, int i3, int i4) {
        return this.a.m(i, i2, i3, i4);
    }

    public boolean n() {
        return this.a.n();
    }

    public gh5 o(int i, int i2, int i3, int i4) {
        return new gh5$b(this).c(s92.b(i, i2, i3, i4)).a();
    }

    public void p(s92[] s92VarArr) {
        this.a.p(s92VarArr);
    }

    public void q(s92 s92Var) {
        this.a.q(s92Var);
    }

    public void r(gh5 gh5Var) {
        this.a.r(gh5Var);
    }

    public WindowInsets s() {
        gh5$k gh5_k = this.a;
        if (gh5_k instanceof gh5$f) {
            return ((gh5$f) gh5_k).c;
        }
        return null;
    }

    public gh5(WindowInsets windowInsets) {
        if (Build$VERSION.SDK_INT >= 30) {
            this.a = new gh5$j(this, windowInsets);
        } else {
            this.a = new gh5$i(this, windowInsets);
        }
    }
}
