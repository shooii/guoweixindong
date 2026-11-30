package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import androidx.media3.exoplayer.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fa5$a {
    public final Handler a;
    public final fa5 b;

    public fa5$a(Handler handler, fa5 fa5Var) {
        this.a = fa5Var != null ? (Handler) fw3.n(handler) : null;
        this.b = fa5Var;
    }

    public static /* synthetic */ void a(fa5$a fa5_a, String str, long j, long j2) {
        ((fa5) f85.h(fa5_a.b)).h(str, j, j2);
    }

    public static /* synthetic */ void b(fa5$a fa5_a, Exception exc) {
        ((fa5) f85.h(fa5_a.b)).o(exc);
    }

    public static /* synthetic */ void c(fa5$a fa5_a, int i, long j) {
        ((fa5) f85.h(fa5_a.b)).t(i, j);
    }

    public static /* synthetic */ void d(fa5$a fa5_a, fp0 fp0Var) {
        fa5_a.getClass();
        fp0Var.c();
        ((fa5) f85.h(fa5_a.b)).p(fp0Var);
    }

    public static /* synthetic */ void e(fa5$a fa5_a, fp0 fp0Var) {
        ((fa5) f85.h(fa5_a.b)).q(fp0Var);
    }

    public static /* synthetic */ void f(fa5$a fa5_a, ha5 ha5Var) {
        ((fa5) f85.h(fa5_a.b)).a(ha5Var);
    }

    public static /* synthetic */ void g(fa5$a fa5_a, long j, int i) {
        ((fa5) f85.h(fa5_a.b)).A(j, i);
    }

    public static /* synthetic */ void h(fa5$a fa5_a, zr1 zr1Var, mp0 mp0Var) {
        ((fa5) f85.h(fa5_a.b)).v(zr1Var, mp0Var);
    }

    public static /* synthetic */ void i(fa5$a fa5_a, String str) {
        ((fa5) f85.h(fa5_a.b)).g(str);
    }

    public static /* synthetic */ void j(fa5$a fa5_a, Object obj, long j) {
        ((fa5) f85.h(fa5_a.b)).u(obj, j);
    }

    public static /* synthetic */ void k(fa5$a fa5_a, b bVar) {
        ((fa5) f85.h(fa5_a.b)).x(bVar);
    }

    public void l(String str, long j, long j2) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new u95(this, str, j, j2));
        }
    }

    public void m(String str) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new z95(this, str));
        }
    }

    public void n(fp0 fp0Var) {
        fp0Var.c();
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ea5(this, fp0Var));
        }
    }

    public void o(int i, long j) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new aa5(this, i, j));
        }
    }

    public void p(fp0 fp0Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ca5(this, fp0Var));
        }
    }

    public void q(zr1 zr1Var, mp0 mp0Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new da5(this, zr1Var, mp0Var));
        }
    }

    public void r(Object obj) {
        if (this.a != null) {
            this.a.post(new x95(this, obj, SystemClock.elapsedRealtime()));
        }
    }

    public void s(long j, int i) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new ba5(this, j, i));
        }
    }

    public void t(Exception exc) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new y95(this, exc));
        }
    }

    public void u(b bVar) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new v95(this, bVar));
        }
    }

    public void v(ha5 ha5Var) {
        Handler handler = this.a;
        if (handler != null) {
            handler.post(new w95(this, ha5Var));
        }
    }
}
