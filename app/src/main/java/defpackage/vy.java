package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vy {
    public final mz c;
    public final Executor d;
    public iy$a g;
    public boolean a = false;
    public boolean b = false;
    public final Object e = new Object();
    public k20$a f = new k20$a();

    public vy(mz mzVar, Executor executor) {
        this.c = mzVar;
        this.d = executor;
    }

    public static /* synthetic */ Object a(vy vyVar, iy$a iy_a) {
        vyVar.d.execute(new sy(vyVar, iy_a));
        return "addCaptureRequestOptions";
    }

    public static /* synthetic */ Object b(vy vyVar, iy$a iy_a) {
        vyVar.d.execute(new ty(vyVar, iy_a));
        return "clearCaptureRequestOptions";
    }

    public static /* synthetic */ void c(vy vyVar, iy$a iy_a) {
        vyVar.r(iy_a);
    }

    public static /* synthetic */ void d(vy vyVar) {
        vyVar.l();
    }

    public static /* synthetic */ void e(vy vyVar, boolean z) {
        vyVar.q(z);
    }

    public static /* synthetic */ void f(vy vyVar, iy$a iy_a) {
        vyVar.r(iy_a);
    }

    public static vy n(z30 z30Var) {
        a40 a40VarB = ((a40) z30Var).b();
        hw3.b(a40VarB instanceof mz, "CameraControl doesn't contain Camera2 implementation.");
        return ((mz) a40VarB).G();
    }

    public yl2 g(g80 g80Var) {
        h(g80Var);
        return vw1.s(iy.a(new py(this)));
    }

    public final void h(g80 g80Var) {
        synchronized (this.e) {
            this.f.d(g80Var);
        }
    }

    public void i(k20$a k20_a) {
        synchronized (this.e) {
            k20_a.e(this.f.a(), bi0$c.ALWAYS_OVERRIDE);
        }
    }

    public yl2 j() {
        k();
        return vw1.s(iy.a(new ry(this)));
    }

    public final void k() {
        synchronized (this.e) {
            this.f = new k20$a();
        }
    }

    public final void l() {
        iy$a iy_a = this.g;
        if (iy_a != null) {
            iy_a.c(null);
            this.g = null;
        }
    }

    public final void m(Exception exc) {
        iy$a iy_a = this.g;
        if (iy_a != null) {
            if (exc == null) {
                exc = new Exception("Camera2CameraControl failed with unknown error.");
            }
            iy_a.f(exc);
            this.g = null;
        }
    }

    public k20 o() {
        k20 k20VarC;
        synchronized (this.e) {
            k20VarC = this.f.c();
        }
        return k20VarC;
    }

    public void p(boolean z) {
        this.d.execute(new qy(this, z));
    }

    public final void q(boolean z) {
        if (this.a == z) {
            return;
        }
        this.a = z;
        if (!z) {
            m(new z30$a("The camera control has became inactive."));
        } else if (this.b) {
            s();
        }
    }

    public final void r(iy$a iy_a) {
        this.b = true;
        m(new z30$a("Camera2CameraControl was updated with new options."));
        this.g = iy_a;
        if (this.a) {
            s();
        }
    }

    public final void s() {
        this.c.t0().a(new uy(this), this.d);
        this.b = false;
    }
}
