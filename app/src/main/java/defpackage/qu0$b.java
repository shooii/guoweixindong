package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qu0$b {
    public final sk4$c a;
    public final d70 b;

    public qu0$b(sk4$c sk4_c, d70 d70Var) {
        sk4_c.getClass();
        d70Var.getClass();
        this.a = sk4_c;
        this.b = d70Var;
    }

    public final void a() {
        this.a.e(this.b);
    }

    public final sk4$c b() {
        return this.a;
    }

    public final d70 c() {
        return this.b;
    }

    public final boolean d() {
        sk4$c$b$a sk4_c_b_a = sk4$c$b.Companion;
        View view = this.a.g().I;
        view.getClass();
        sk4$c$b sk4_c_bA = sk4_c_b_a.a(view);
        sk4$c$b sk4_c_bF = this.a.f();
        if (sk4_c_bA == sk4_c_bF) {
            return true;
        }
        sk4$c$b sk4_c_b = sk4$c$b.VISIBLE;
        return (sk4_c_bA == sk4_c_b || sk4_c_bF == sk4_c_b) ? false : true;
    }
}
