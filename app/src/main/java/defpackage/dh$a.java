package defpackage;

import android.os.Handler;
import androidx.media3.exoplayer.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class dh$a {
    public final Handler a;
    public final dh b;

    public dh$a(Handler handler, dh dhVar) {
        this.a = dhVar != null ? (Handler) fw3.n(handler) : null;
        this.b = dhVar;
    }

    public static /* synthetic */ void a(dh$a dh_a, boolean z) {
        ((dh) f85.h(dh_a.b)).e(z);
    }

    public static /* synthetic */ void b(dh$a dh_a, int i, long j, long j2) {
        ((dh) f85.h(dh_a.b)).y(i, j, j2);
    }

    public static /* synthetic */ void c(dh$a dh_a, fp0 fp0Var) {
        ((dh) f85.h(dh_a.b)).z(fp0Var);
    }

    public static /* synthetic */ void d(dh$a dh_a, fp0 fp0Var) {
        dh_a.getClass();
        fp0Var.c();
        ((dh) f85.h(dh_a.b)).r(fp0Var);
    }

    public static /* synthetic */ void e(dh$a dh_a, b bVar) {
        ((dh) f85.h(dh_a.b)).D(bVar);
    }

    public static /* synthetic */ void f(dh$a dh_a, long j) {
        ((dh) f85.h(dh_a.b)).m(j);
    }

    public static /* synthetic */ void g(dh$a dh_a, eh$a eh_a) {
        ((dh) f85.h(dh_a.b)).c(eh_a);
    }

    public static /* synthetic */ void h(dh$a dh_a, Exception exc) {
        ((dh) f85.h(dh_a.b)).w(exc);
    }

    public static /* synthetic */ void i(dh$a dh_a, zr1 zr1Var, mp0 mp0Var) {
        ((dh) f85.h(dh_a.b)).k(zr1Var, mp0Var);
    }

    public static /* synthetic */ void j(dh$a dh_a, eh$a eh_a) {
        ((dh) f85.h(dh_a.b)).d(eh_a);
    }

    public static /* synthetic */ void k(dh$a dh_a, int i) {
        ((dh) f85.h(dh_a.b)).b(i);
    }

    public static /* synthetic */ void l(dh$a dh_a, Exception exc) {
        ((dh) f85.h(dh_a.b)).f(exc);
    }

    public static /* synthetic */ void m(dh$a dh_a, String str, long j, long j2) {
        ((dh) f85.h(dh_a.b)).j(str, j, j2);
    }

    public static /* synthetic */ void n(dh$a dh_a, String str) {
        ((dh) f85.h(dh_a.b)).i(str);
    }

    public void A(boolean z) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ah(this, z));
        }
    }

    public void B(int i, long j, long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new rg(this, i, j, j2));
        }
    }

    public void o(Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new pg(this, exc));
        }
    }

    public void p(b bVar) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ch(this, bVar));
        }
    }

    public void q(int i) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new bh(this, i));
        }
    }

    public void r(Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new yg(this, exc));
        }
    }

    public void s(eh$a eh_a) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new xg(this, eh_a));
        }
    }

    public void t(eh$a eh_a) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new tg(this, eh_a));
        }
    }

    public void u(String str, long j, long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ug(this, str, j, j2));
        }
    }

    public void v(String str) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new vg(this, str));
        }
    }

    public void w(fp0 fp0Var) {
        fp0Var.c();
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new qg(this, fp0Var));
        }
    }

    public void x(fp0 fp0Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new wg(this, fp0Var));
        }
    }

    public void y(zr1 zr1Var, mp0 mp0Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new zg(this, zr1Var, mp0Var));
        }
    }

    public void z(long j) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new sg(this, j));
        }
    }
}
