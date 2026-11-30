package defpackage;

import android.os.Handler;
import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dt0$h implements ct0$b {
    public final /* synthetic */ dt0 a;

    public dt0$h(dt0 dt0Var) {
        this.a = dt0Var;
    }

    public static /* synthetic */ void c(ct0 ct0Var) {
        ct0Var.f(null);
    }

    @Override // defpackage.ct0$b
    public void a(ct0 ct0Var, int i) {
        if (dt0.m(this.a) != -9223372036854775807L) {
            dt0.n(this.a).remove(ct0Var);
            ((Handler) fw3.n(dt0.o(this.a))).removeCallbacksAndMessages(ct0Var);
        }
    }

    @Override // defpackage.ct0$b
    public void b(ct0 ct0Var, int i) {
        if (i == 1 && dt0.p(this.a) > 0 && dt0.m(this.a) != -9223372036854775807L) {
            dt0.n(this.a).add(ct0Var);
            ((Handler) fw3.n(dt0.o(this.a))).postAtTime(new gt0(ct0Var), ct0Var, SystemClock.uptimeMillis() + dt0.m(this.a));
        } else if (i == 0) {
            dt0.l(this.a).remove(ct0Var);
            if (dt0.q(this.a) == ct0Var) {
                dt0.r(this.a, null);
            }
            if (dt0.e(this.a) == ct0Var) {
                dt0.f(this.a, null);
            }
            dt0.g(this.a).d(ct0Var);
            if (dt0.m(this.a) != -9223372036854775807L) {
                ((Handler) fw3.n(dt0.o(this.a))).removeCallbacksAndMessages(ct0Var);
                dt0.n(this.a).remove(ct0Var);
            }
        }
        dt0.h(this.a);
    }

    public /* synthetic */ dt0$h(dt0 dt0Var, dt0$a dt0_a) {
        this(dt0Var);
    }
}
