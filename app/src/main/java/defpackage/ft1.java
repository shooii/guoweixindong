package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ft1 {
    public final ht1 a;

    public ft1(ht1 ht1Var) {
        this.a = ht1Var;
    }

    public static ft1 b(ht1 ht1Var) {
        return new ft1((ht1) hw3.h(ht1Var, "callbacks == null"));
    }

    public void a(ws1 ws1Var) {
        ht1 ht1Var = this.a;
        ht1Var.e.k(ht1Var, ht1Var, ws1Var);
    }

    public void c() {
        this.a.e.v();
    }

    public boolean d(MenuItem menuItem) {
        return this.a.e.y(menuItem);
    }

    public void e() {
        this.a.e.z();
    }

    public void f() {
        this.a.e.B();
    }

    public void g() {
        this.a.e.K();
    }

    public void h() {
        this.a.e.O();
    }

    public void i() {
        this.a.e.P();
    }

    public void j() {
        this.a.e.R();
    }

    public boolean k() {
        return this.a.e.Y(true);
    }

    public qt1 l() {
        return this.a.e;
    }

    public void m() {
        this.a.e.Q0();
    }

    public View n(View view, String str, Context context, AttributeSet attributeSet) {
        return this.a.e.u0().onCreateView(view, str, context, attributeSet);
    }
}
