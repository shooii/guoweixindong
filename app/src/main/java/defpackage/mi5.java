package defpackage;

import android.graphics.Rect;
import android.os.Build$VERSION;
import android.os.Looper;
import android.util.Range;
import androidx.lifecycle.l;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mi5 {
    public final mz a;
    public final Executor b;
    public final pi5 c;
    public final f33 d;
    public final mi5$b e;
    public boolean f = false;
    public mz$c g = new mi5$a(this);

    public mi5(mz mzVar, r30 r30Var, Executor executor) {
        this.a = mzVar;
        this.b = executor;
        mi5$b mi5_bD = d(r30Var);
        this.e = mi5_bD;
        pi5 pi5Var = new pi5(mi5_bD.f(), mi5_bD.b());
        this.c = pi5Var;
        pi5Var.e(1.0f);
        this.d = new f33(q82.f(pi5Var));
        mzVar.B(this.g);
    }

    public static /* synthetic */ void a(mi5 mi5Var, iy$a iy_a, oi5 oi5Var) {
        mi5Var.l(iy_a, oi5Var);
    }

    public static /* synthetic */ Object b(mi5 mi5Var, oi5 oi5Var, iy$a iy_a) {
        mi5Var.b.execute(new li5(mi5Var, iy_a, oi5Var));
        return "setZoomRatio";
    }

    public static mi5$b d(r30 r30Var) {
        return i(r30Var) ? new s9(r30Var) : new ll0(r30Var);
    }

    public static oi5 f(r30 r30Var) {
        mi5$b mi5_bD = d(r30Var);
        pi5 pi5Var = new pi5(mi5_bD.f(), mi5_bD.b());
        pi5Var.e(1.0f);
        return q82.f(pi5Var);
    }

    public static Range g(r30 r30Var) {
        try {
            return (Range) r30Var.a(r9.a());
        } catch (AssertionError e) {
            wn2.m("ZoomControl", "AssertionError, fail to get camera characteristic.", e);
            return null;
        }
    }

    public static boolean i(r30 r30Var) {
        return Build$VERSION.SDK_INT >= 30 && g(r30Var) != null;
    }

    public void c(k20$a k20_a) {
        this.e.c(k20_a);
    }

    public Rect e() {
        return this.e.g();
    }

    public l h() {
        return this.d;
    }

    public void j(boolean z) {
        oi5 oi5VarF;
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            return;
        }
        synchronized (this.c) {
            this.c.e(1.0f);
            oi5VarF = q82.f(this.c);
        }
        m(oi5VarF);
        this.e.e();
        this.a.u0();
    }

    public yl2 k(float f) {
        oi5 oi5VarF;
        synchronized (this.c) {
            try {
                this.c.e(f);
                oi5VarF = q82.f(this.c);
            } catch (IllegalArgumentException e) {
                return vw1.n(e);
            }
        }
        m(oi5VarF);
        return iy.a(new ki5(this, oi5VarF));
    }

    public final void l(iy$a iy_a, oi5 oi5Var) {
        oi5 oi5VarF;
        if (this.f) {
            this.e.d(oi5Var.d(), iy_a);
            this.a.u0();
            return;
        }
        synchronized (this.c) {
            this.c.e(1.0f);
            oi5VarF = q82.f(this.c);
        }
        m(oi5VarF);
        iy_a.f(new z30$a("Camera is not active."));
    }

    public final void m(oi5 oi5Var) {
        Looper looperMyLooper = Looper.myLooper();
        Looper mainLooper = Looper.getMainLooper();
        f33 f33Var = this.d;
        if (looperMyLooper == mainLooper) {
            f33Var.n(oi5Var);
        } else {
            f33Var.l(oi5Var);
        }
    }
}
