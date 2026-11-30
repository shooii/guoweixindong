package defpackage;

import android.content.Context;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a50 {
    public static final String n = "a50";
    public j60 a;
    public i60 b;
    public c50 c;
    public Handler d;
    public m21 e;
    public Handler h;
    public boolean f = false;
    public boolean g = true;
    public c60 i = new c60();
    public Runnable j = new a50$a(this);
    public Runnable k = new a50$b(this);
    public Runnable l = new a50$c(this);
    public Runnable m = new a50$d(this);

    public a50(Context context) {
        d85.a();
        this.a = j60.d();
        c50 c50Var = new c50(context);
        this.c = c50Var;
        c50Var.o(this.i);
        this.h = new Handler();
    }

    public static /* synthetic */ void a(a50 a50Var, boolean z) {
        a50Var.c.t(z);
    }

    public static /* synthetic */ void b(a50 a50Var, xw3 xw3Var) {
        a50Var.c.m(xw3Var);
    }

    public static /* synthetic */ void c(a50 a50Var, xw3 xw3Var) {
        if (a50Var.f) {
            a50Var.a.c(new z40(a50Var, xw3Var));
        }
    }

    public static /* synthetic */ String d() {
        return n;
    }

    public static /* synthetic */ c50 e(a50 a50Var) {
        return a50Var.c;
    }

    public static /* synthetic */ void f(a50 a50Var, Exception exc) {
        a50Var.q(exc);
    }

    public static /* synthetic */ Handler g(a50 a50Var) {
        return a50Var.d;
    }

    public static /* synthetic */ xi4 h(a50 a50Var) {
        return a50Var.o();
    }

    public static /* synthetic */ i60 i(a50 a50Var) {
        return a50Var.b;
    }

    public static /* synthetic */ boolean j(a50 a50Var, boolean z) {
        a50Var.g = z;
        return z;
    }

    public static /* synthetic */ j60 k(a50 a50Var) {
        return a50Var.a;
    }

    public void l() {
        d85.a();
        if (this.f) {
            this.a.c(this.m);
        } else {
            this.g = true;
        }
        this.f = false;
    }

    public void m() {
        d85.a();
        z();
        this.a.c(this.k);
    }

    public m21 n() {
        return this.e;
    }

    public final xi4 o() {
        return this.c.h();
    }

    public boolean p() {
        return this.g;
    }

    public final void q(Exception exc) {
        Handler handler = this.d;
        if (handler != null) {
            handler.obtainMessage(g14.d, exc).sendToTarget();
        }
    }

    public void r() {
        d85.a();
        this.f = true;
        this.g = false;
        this.a.e(this.j);
    }

    public void s(xw3 xw3Var) {
        this.h.post(new x40(this, xw3Var));
    }

    public void t(c60 c60Var) {
        if (this.f) {
            return;
        }
        this.i = c60Var;
        this.c.o(c60Var);
    }

    public void u(m21 m21Var) {
        this.e = m21Var;
        this.c.q(m21Var);
    }

    public void v(Handler handler) {
        this.d = handler;
    }

    public void w(i60 i60Var) {
        this.b = i60Var;
    }

    public void x(boolean z) {
        d85.a();
        if (this.f) {
            this.a.c(new y40(this, z));
        }
    }

    public void y() {
        d85.a();
        z();
        this.a.c(this.l);
    }

    public final void z() {
        if (this.f) {
            return;
        }
        uk5.a("CameraInstance is not open");
    }
}
