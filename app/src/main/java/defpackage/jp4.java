package defpackage;

import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jp4 {
    public final fu3 a;
    public final fu3$d b;
    public final jp4$b c;
    public final jc0 d;
    public final iz4$b e = new iz4$b();
    public final mz1 f;
    public final jp4$c g;
    public final jp4$d h;
    public final jp4$e i;
    public final jp4$f j;

    public jp4(fu3 fu3Var, jp4$b jp4_b, jc0 jc0Var, int i, int i2, int i3, int i4) {
        this.a = fu3Var;
        this.c = jp4_b;
        this.d = jc0Var;
        this.f = jc0Var.c(fu3Var.t(), new ip4(this));
        this.g = new jp4$c(this, i);
        this.h = new jp4$d(this, i2);
        this.i = new jp4$e(this, i3);
        this.j = new jp4$f(this, i4);
        jp4$a jp4_a = new jp4$a(this);
        this.b = jp4_a;
        fu3Var.C(jp4_a);
    }

    public static /* synthetic */ boolean a(jp4 jp4Var, Message message) {
        return jp4Var.h(message);
    }

    public static /* synthetic */ void b(jp4 jp4Var) {
        jp4Var.i();
    }

    public static /* synthetic */ fu3 c(jp4 jp4Var) {
        return jp4Var.a;
    }

    public static /* synthetic */ mz1 d(jp4 jp4Var) {
        return jp4Var.f;
    }

    public static /* synthetic */ iz4$b e(jp4 jp4Var) {
        return jp4Var.e;
    }

    public static /* synthetic */ jc0 f(jp4 jp4Var) {
        return jp4Var.d;
    }

    public static /* synthetic */ jp4$b g(jp4 jp4Var) {
        return jp4Var.c;
    }

    public final boolean h(Message message) {
        int i = message.what;
        if (i == 1) {
            this.g.a();
            return true;
        }
        if (i == 2) {
            this.h.a();
            return true;
        }
        if (i == 3) {
            this.i.a();
            return true;
        }
        if (i != 4) {
            return false;
        }
        this.j.a();
        return true;
    }

    public final void i() {
        this.g.a();
        this.h.a();
        this.i.a();
        this.j.a();
    }

    public void j() {
        this.f.f(null);
        this.a.O(this.b);
    }
}
