package defpackage;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt0$f implements f41$b {
    public final e41$a b;
    public x31 c;
    public boolean d;
    public final /* synthetic */ dt0 e;

    public dt0$f(dt0 dt0Var, e41$a e41_a) {
        this.e = dt0Var;
        this.b = e41_a;
    }

    public static /* synthetic */ void b(dt0$f dt0_f, zr1 zr1Var) {
        if (dt0.p(dt0_f.e) == 0 || dt0_f.d) {
            return;
        }
        dt0 dt0Var = dt0_f.e;
        dt0_f.c = dt0.k(dt0Var, (Looper) fw3.n(dt0.j(dt0Var)), dt0_f.b, zr1Var, false);
        dt0.i(dt0_f.e).add(dt0_f);
    }

    public static /* synthetic */ void c(dt0$f dt0_f) {
        if (dt0_f.d) {
            return;
        }
        x31 x31Var = dt0_f.c;
        if (x31Var != null) {
            x31Var.f(dt0_f.b);
        }
        dt0.i(dt0_f.e).remove(dt0_f);
        dt0_f.d = true;
    }

    public void d(zr1 zr1Var) {
        ((Handler) fw3.n(dt0.o(this.e))).post(new et0(this, zr1Var));
    }

    @Override // defpackage.f41$b
    public void release() {
        f85.V0((Handler) fw3.n(dt0.o(this.e)), new ft0(this));
    }
}
