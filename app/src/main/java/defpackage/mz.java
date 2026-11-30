package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Key;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build$VERSION;
import android.util.Rational;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class mz implements a40 {
    public int A;
    public long B;
    public final mz$a C;
    public final mz$b b;
    public final Executor c;
    public final Object d = new Object();
    public final r30 e;
    public final a40$d f;
    public final mf4$b g;
    public final nr1 h;
    public final mi5 i;
    public final d15 j;
    public final op2 k;
    public final ed1 l;
    public ri5 m;
    public final vy n;
    public final y00 o;
    public final ta5 p;
    public int q;
    public i62$i r;
    public volatile int s;
    public volatile int t;
    public volatile boolean u;
    public volatile int v;
    public final oi w;
    public boolean x;
    public final AtomicLong y;
    public volatile yl2 z;

    public mz(r30 r30Var, ScheduledExecutorService scheduledExecutorService, Executor executor, a40$d a40_d, xz3 xz3Var) {
        mf4$b mf4_b = new mf4$b();
        this.g = mf4_b;
        this.q = 0;
        this.s = 0;
        this.u = false;
        this.v = 2;
        this.x = true;
        this.y = new AtomicLong(0L);
        this.z = vw1.p(null);
        this.A = 1;
        this.B = 0L;
        mz$a mz_a = new mz$a();
        this.C = mz_a;
        this.e = r30Var;
        this.f = a40_d;
        this.c = executor;
        this.p = new ta5(executor);
        mz$b mz_b = new mz$b(executor);
        this.b = mz_b;
        mf4_b.z(this.A);
        mf4_b.j(m70.e(mz_b));
        mf4_b.j(mz_a);
        this.l = new ed1(this, r30Var, executor);
        this.h = new nr1(this, scheduledExecutorService, executor, xz3Var);
        this.i = new mi5(this, r30Var, executor);
        this.j = new d15(this, r30Var, executor);
        this.t = r30Var.c();
        this.k = new op2(this, r30Var, executor);
        this.m = new vi5(r30Var, executor);
        this.w = new oi(xz3Var);
        this.n = new vy(this, executor);
        this.o = new y00(this, r30Var, xz3Var, executor, scheduledExecutorService);
    }

    public static /* synthetic */ boolean A(long j, iy$a iy_a, TotalCaptureResult totalCaptureResult) {
        if (!g0(totalCaptureResult, j)) {
            return false;
        }
        iy_a.c(null);
        return true;
    }

    public static int T(r30 r30Var, int i) {
        int[] iArr = (int[]) r30Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (e0(i, iArr)) {
            return i;
        }
        return e0(1, iArr) ? 1 : 0;
    }

    public static boolean e0(int i, int[] iArr) {
        for (int i2 : iArr) {
            if (i == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean g0(TotalCaptureResult totalCaptureResult, long j) {
        Long l;
        if (totalCaptureResult.getRequest() == null) {
            return false;
        }
        Object tag = totalCaptureResult.getRequest().getTag();
        return (tag instanceof pv4) && (l = (Long) ((pv4) tag).d("CameraControlSessionUpdateId")) != null && l.longValue() >= j;
    }

    public static /* synthetic */ Object p(mz mzVar, iy$a iy_a) {
        mzVar.getClass();
        try {
            mzVar.c.execute(new iz(mzVar, iy_a));
            return "isRepeatingRequestAvailable";
        } catch (RejectedExecutionException unused) {
            iy_a.f(new RuntimeException("Unable to check if repeating request is available. Camera executor shut down."));
            return "isRepeatingRequestAvailable";
        }
    }

    public static /* synthetic */ void s(mz mzVar, iy$a iy_a) {
        vw1.t(mzVar.v0(mzVar.u0()), iy_a);
    }

    public static /* synthetic */ yl2 t(mz mzVar, int i, int i2, int i3, Void r4) {
        return vw1.p(mzVar.o.c(i, i2, i3));
    }

    public static /* synthetic */ void u(mz mzVar, u20 u20Var) {
        mzVar.C.i(u20Var);
    }

    public static /* synthetic */ Object v(mz mzVar, long j, iy$a iy_a) {
        mzVar.getClass();
        mzVar.B(new az(j, iy_a));
        return "waitForSessionUpdateId:" + j;
    }

    public static /* synthetic */ void w(mz mzVar, iy$a iy_a) {
        iy_a.c(Boolean.valueOf(mzVar.x));
    }

    public static /* synthetic */ Object x(mz mzVar, iy$a iy_a) {
        mzVar.c.execute(new xy(mzVar, iy_a));
        return "updateSessionConfigAsync";
    }

    public static /* synthetic */ void y(mz mzVar, Executor executor, u20 u20Var) {
        mzVar.C.h(executor, u20Var);
    }

    public static /* synthetic */ yl2 z(mz mzVar, List list, int i, int i2, int i3, Void r5) {
        return mzVar.o.h(list, i, i2, i3);
    }

    public void B(mz$c mz_c) {
        this.b.b(mz_c);
    }

    public void C(Executor executor, u20 u20Var) {
        this.c.execute(new dz(this, executor, u20Var));
    }

    public void D() {
        synchronized (this.d) {
            try {
                int i = this.q;
                if (i == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                this.q = i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void E(boolean z) {
        if (this.u == z) {
            return;
        }
        if (z && h0()) {
            k0();
            this.s = 0;
            this.j.f();
        }
        this.u = z;
        u0();
    }

    public void F(int i) {
        if (this.u) {
            return;
        }
        this.s = i;
        if (i == 0) {
            k0();
        }
        u0();
    }

    public vy G() {
        return this.n;
    }

    public Rect H() {
        return this.i.e();
    }

    public ed1 I() {
        return this.l;
    }

    public int J() {
        return this.v;
    }

    public nr1 K() {
        return this.h;
    }

    public op2 L() {
        return this.k;
    }

    public int M() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int N() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AF);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public int O() {
        Integer num = (Integer) this.e.a(CameraCharacteristics.CONTROL_MAX_REGIONS_AWB);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public i62$i P() {
        return this.r;
    }

    public mf4 Q() {
        this.g.z(this.A);
        this.g.u(R());
        this.g.o("CameraControlSessionUpdateId", Long.valueOf(this.B));
        return this.g.p();
    }

    public bi0 R() {
        k20$a k20_a = new k20$a();
        CaptureRequest$Key captureRequest$Key = CaptureRequest.CONTROL_MODE;
        bi0$c bi0_c = bi0$c.REQUIRED;
        k20_a.g(captureRequest$Key, 1, bi0_c);
        this.h.p(k20_a);
        this.i.c(k20_a);
        int iA = this.h.J() ? 5 : 1;
        if (this.u) {
            iA = 6;
        } else if (h0()) {
            k20_a.g(CaptureRequest.FLASH_MODE, 2, bi0_c);
            if (Build$VERSION.SDK_INT >= 35) {
                if (this.s == 1) {
                    k20_a.g(wy.a(), Integer.valueOf(this.t), bi0_c);
                } else if (this.s == 2) {
                    k20_a.g(wy.a(), Integer.valueOf(this.e.c()), bi0_c);
                }
            }
        } else {
            int i = this.v;
            if (i == 0) {
                iA = this.w.a(2);
            } else if (i == 1) {
                iA = 3;
            } else if (i == 2) {
                iA = 1;
            }
        }
        k20_a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(S(iA)), bi0_c);
        k20_a.g(CaptureRequest.CONTROL_AWB_MODE, Integer.valueOf(V(1)), bi0_c);
        this.l.h(k20_a);
        this.n.i(k20_a);
        return k20_a.c();
    }

    public int S(int i) {
        return T(this.e, i);
    }

    public int U(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AF_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (e0(i, iArr)) {
            return i;
        }
        if (e0(4, iArr)) {
            return 4;
        }
        return e0(1, iArr) ? 1 : 0;
    }

    public final int V(int i) {
        int[] iArr = (int[]) this.e.a(CameraCharacteristics.CONTROL_AWB_AVAILABLE_MODES);
        if (iArr == null) {
            return 0;
        }
        if (e0(i, iArr)) {
            return i;
        }
        return e0(1, iArr) ? 1 : 0;
    }

    public d15 W() {
        return this.j;
    }

    public int X() {
        int i;
        synchronized (this.d) {
            i = this.q;
        }
        return i;
    }

    public mi5 Y() {
        return this.i;
    }

    public ri5 Z() {
        return this.m;
    }

    @Override // defpackage.a40
    public void a(mf4$b mf4_b) {
        this.m.a(mf4_b);
    }

    public void a0() {
        synchronized (this.d) {
            this.q++;
        }
    }

    public final boolean b0() {
        return X() > 0;
    }

    @Override // defpackage.a40
    public void c() {
        this.m.c();
    }

    public boolean c0() {
        int iA = this.p.a();
        wn2.a("Camera2CameraControlImp", "isInVideoUsage: mVideoUsageControl value = " + iA);
        return iA > 0;
    }

    @Override // defpackage.a40
    public void d(bi0 bi0Var) {
        this.n.g(g80$a.e(bi0Var).d()).a(new ez(), b70.a());
    }

    public boolean d0() {
        return this.u;
    }

    @Override // defpackage.a40
    public yl2 e(List list, int i, int i2) {
        if (b0()) {
            return lw1.b(vw1.s(this.z)).f(new yy(this, list, i, J(), i2), this.c);
        }
        wn2.l("Camera2CameraControlImp", "Camera is not active.");
        return vw1.n(new z30$a("Camera is not active."));
    }

    @Override // defpackage.z30
    public yl2 f() {
        if (b0()) {
            return !f0() ? vw1.n(new z30$a("Repeating request is not available possibly because it's disable for the ImageCapture.")) : vw1.s(this.h.r());
        }
        return vw1.n(new z30$a("Camera is not active."));
    }

    public final boolean f0() {
        try {
            return ((Boolean) iy.a(new cz(this)).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e) {
            uy4.a("Unable to check if repeating request is available.", e);
            return false;
        }
    }

    @Override // defpackage.z30
    public yl2 g(float f) {
        return !b0() ? vw1.n(new z30$a("Camera is not active.")) : vw1.s(this.i.k(f));
    }

    @Override // defpackage.a40
    public void h(int i) {
        if (!b0()) {
            wn2.l("Camera2CameraControlImp", "Camera is not active.");
            return;
        }
        this.v = i;
        wn2.a("Camera2CameraControlImp", "setFlashMode: mFlashMode = " + this.v);
        ri5 ri5Var = this.m;
        boolean z = true;
        if (this.v != 1 && this.v != 0) {
            z = false;
        }
        ri5Var.d(z);
        this.z = t0();
    }

    public boolean h0() {
        return this.s != 0;
    }

    @Override // defpackage.a40
    public void i(i62$i i62_i) {
        this.r = i62_i;
    }

    public void i0(mz$c mz_c) {
        this.b.c(mz_c);
    }

    @Override // defpackage.z30
    public yl2 j(boolean z) {
        return !b0() ? vw1.n(new z30$a("Camera is not active.")) : vw1.s(this.j.d(z));
    }

    public void j0(u20 u20Var) {
        this.c.execute(new fz(this, u20Var));
    }

    @Override // defpackage.a40
    public bi0 k() {
        return this.n.o();
    }

    public final void k0() {
        o70$a o70_a = new o70$a();
        o70_a.t(this.A);
        o70_a.u(true);
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(S(1)));
        k20_a.f(CaptureRequest.FLASH_MODE, 0);
        o70_a.e(k20_a.c());
        s0(Collections.singletonList(o70_a.h()));
    }

    @Override // defpackage.a40
    public yl2 l(int i, int i2) {
        if (b0()) {
            return lw1.b(vw1.s(this.z)).f(new bz(this, i, J(), i2), this.c);
        }
        wn2.l("Camera2CameraControlImp", "Camera is not active.");
        return vw1.n(new z30$a("Camera is not active."));
    }

    public void l0() {
        q0(1);
    }

    @Override // defpackage.z30
    public yl2 m(xq1 xq1Var) {
        if (b0()) {
            return !f0() ? vw1.n(new z30$a("Repeating request is not available possibly because it's disable for the ImageCapture.")) : vw1.s(this.h.R(xq1Var));
        }
        return vw1.n(new z30$a("Camera is not active."));
    }

    public void m0(boolean z) {
        wn2.a("Camera2CameraControlImp", "setActive: isActive = " + z);
        this.h.N(z);
        this.i.j(z);
        this.k.d(z);
        this.j.i(z);
        this.l.g(z);
        this.n.p(z);
        if (z) {
            return;
        }
        this.r = null;
        this.p.b();
    }

    @Override // defpackage.z30
    public yl2 n(int i) {
        return !b0() ? vw1.n(new z30$a("Camera is not active.")) : this.l.i(i);
    }

    public void n0(boolean z) {
        this.x = z;
    }

    @Override // defpackage.a40
    public void o() {
        this.n.j().a(new gz(), b70.a());
    }

    public void o0(boolean z) {
        this.k.f(z);
    }

    public void p0(Rational rational) {
        this.h.O(rational);
    }

    public void q0(int i) {
        this.A = i;
        this.h.P(i);
        this.o.g(this.A);
    }

    public void r0(boolean z) {
        this.m.e(z);
    }

    public void s0(List list) {
        this.f.b(list);
    }

    public yl2 t0() {
        return vw1.s(iy.a(new hz(this)));
    }

    public long u0() {
        this.B = this.y.getAndIncrement();
        this.f.a();
        return this.B;
    }

    public final yl2 v0(long j) {
        return iy.a(new zy(this, j));
    }

    public static /* synthetic */ void q() {
    }

    public static /* synthetic */ void r() {
    }
}
