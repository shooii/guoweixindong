package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureRequest$Key;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.hardware.camera2.params.MeteringRectangle;
import android.util.Rational;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nr1 {
    public static final MeteringRectangle[] x = new MeteringRectangle[0];
    public final mz a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final ny2 f;
    public ScheduledFuture i;
    public ScheduledFuture j;
    public MeteringRectangle[] q;
    public MeteringRectangle[] r;
    public MeteringRectangle[] s;
    public iy$a t;
    public iy$a u;
    public boolean v;
    public mz$c w;
    public volatile boolean d = false;
    public volatile Rational e = null;
    public boolean g = false;
    public Integer h = 0;
    public long k = 0;
    public boolean l = false;
    public boolean m = false;
    public int n = 1;
    public mz$c o = null;
    public mz$c p = null;

    public nr1(mz mzVar, ScheduledExecutorService scheduledExecutorService, Executor executor, xz3 xz3Var) {
        MeteringRectangle[] meteringRectangleArr = x;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.t = null;
        this.u = null;
        this.v = false;
        this.w = null;
        this.a = mzVar;
        this.b = executor;
        this.c = scheduledExecutorService;
        this.f = new ny2(xz3Var);
    }

    public static PointF F(ly2 ly2Var, Rational rational, Rational rational2, int i, ny2 ny2Var) {
        if (ly2Var.b() != null) {
            rational2 = ly2Var.b();
        }
        PointF pointFA = ny2Var.a(ly2Var, i);
        if (!rational2.equals(rational)) {
            if (rational2.compareTo(rational) > 0) {
                float fDoubleValue = (float) (rational2.doubleValue() / rational.doubleValue());
                pointFA.y = (((float) ((((double) fDoubleValue) - 1.0d) / 2.0d)) + pointFA.y) * (1.0f / fDoubleValue);
                return pointFA;
            }
            float fDoubleValue2 = (float) (rational.doubleValue() / rational2.doubleValue());
            pointFA.x = (((float) ((((double) fDoubleValue2) - 1.0d) / 2.0d)) + pointFA.x) * (1.0f / fDoubleValue2);
        }
        return pointFA;
    }

    public static MeteringRectangle G(ly2 ly2Var, PointF pointF, Rect rect) {
        int iWidth = (int) (rect.left + (pointF.x * rect.width()));
        int iHeight = (int) (rect.top + (pointF.y * rect.height()));
        int iA = ((int) (ly2Var.a() * rect.width())) / 2;
        int iA2 = ((int) (ly2Var.a() * rect.height())) / 2;
        Rect rect2 = new Rect(iWidth - iA, iHeight - iA2, iWidth + iA, iHeight + iA2);
        rect2.left = M(rect2.left, rect.right, rect.left);
        rect2.right = M(rect2.right, rect.right, rect.left);
        rect2.top = M(rect2.top, rect.bottom, rect.top);
        rect2.bottom = M(rect2.bottom, rect.bottom, rect.top);
        return new MeteringRectangle(rect2, 1000);
    }

    public static boolean L(ly2 ly2Var) {
        return ly2Var.c() >= BitmapDescriptorFactory.HUE_RED && ly2Var.c() <= 1.0f && ly2Var.d() >= BitmapDescriptorFactory.HUE_RED && ly2Var.d() <= 1.0f;
    }

    public static int M(int i, int i2, int i3) {
        return Math.min(Math.max(i, i3), i2);
    }

    public static /* synthetic */ boolean a(nr1 nr1Var, int i, long j, TotalCaptureResult totalCaptureResult) {
        nr1Var.getClass();
        if (((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)).intValue() != i || !mz.g0(totalCaptureResult, j)) {
            return false;
        }
        nr1Var.w();
        return true;
    }

    public static /* synthetic */ void b(nr1 nr1Var, boolean z, iy$a iy_a) {
        nr1Var.a.i0(nr1Var.w);
        nr1Var.v = z;
        nr1Var.z(iy_a);
    }

    public static /* synthetic */ Object c(nr1 nr1Var, xq1 xq1Var, long j, iy$a iy_a) {
        nr1Var.b.execute(new lr1(nr1Var, iy_a, xq1Var, j));
        return "startFocusAndMetering";
    }

    public static /* synthetic */ void d(nr1 nr1Var, long j) {
        nr1Var.b.execute(new cr1(nr1Var, j));
    }

    public static /* synthetic */ void e(nr1 nr1Var, long j) {
        nr1Var.b.execute(new dr1(nr1Var, j));
    }

    public static /* synthetic */ Object f(nr1 nr1Var, boolean z, iy$a iy_a) {
        nr1Var.b.execute(new fr1(nr1Var, z, iy_a));
        return "enableExternalFlashAeMode";
    }

    public static /* synthetic */ void g(nr1 nr1Var, iy$a iy_a) {
        nr1Var.s(iy_a);
    }

    public static /* synthetic */ void h(nr1 nr1Var, iy$a iy_a) {
        nr1Var.V(iy_a);
    }

    public static /* synthetic */ boolean i(nr1 nr1Var, long j, iy$a iy_a, TotalCaptureResult totalCaptureResult) {
        nr1Var.getClass();
        boolean z = ((Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_MODE)).intValue() == 5;
        wn2.a("FocusMeteringControl", "enableExternalFlashAeMode: isAeModeExternalFlash = " + z);
        if (z != nr1Var.v || !mz.g0(totalCaptureResult, j)) {
            return false;
        }
        wn2.a("FocusMeteringControl", "enableExternalFlashAeMode: session updated with isAeModeExternalFlash = " + z);
        if (iy_a != null) {
            iy_a.c(null);
        }
        return true;
    }

    public static /* synthetic */ Object j(nr1 nr1Var, iy$a iy_a) {
        nr1Var.b.execute(new gr1(nr1Var, iy_a));
        return "triggerAePrecapture";
    }

    public static /* synthetic */ void k(nr1 nr1Var, long j) {
        if (j == nr1Var.k) {
            nr1Var.m = false;
            nr1Var.v(false);
        }
    }

    public static /* synthetic */ boolean l(nr1 nr1Var, boolean z, long j, TotalCaptureResult totalCaptureResult) {
        nr1Var.getClass();
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
        if (nr1Var.Q()) {
            if (!z || num == null) {
                nr1Var.m = true;
                nr1Var.l = true;
            } else if (nr1Var.h.intValue() == 3) {
                if (num.intValue() == 4) {
                    nr1Var.m = true;
                    nr1Var.l = true;
                } else if (num.intValue() == 5) {
                    nr1Var.m = false;
                    nr1Var.l = true;
                }
            }
        }
        if (nr1Var.l && mz.g0(totalCaptureResult, j)) {
            nr1Var.v(nr1Var.m);
            return true;
        }
        if (!nr1Var.h.equals(num) && num != null) {
            nr1Var.h = num;
        }
        return false;
    }

    public static /* synthetic */ void m(nr1 nr1Var, long j) {
        if (j == nr1Var.k) {
            nr1Var.t();
        }
    }

    public static /* synthetic */ Object n(nr1 nr1Var, iy$a iy_a) {
        nr1Var.b.execute(new kr1(nr1Var, iy_a));
        return "cancelFocusAndMetering";
    }

    public static /* synthetic */ void o(nr1 nr1Var, iy$a iy_a, xq1 xq1Var, long j) {
        nr1Var.T(iy_a, xq1Var, j);
    }

    public final void A(MeteringRectangle[] meteringRectangleArr, MeteringRectangle[] meteringRectangleArr2, MeteringRectangle[] meteringRectangleArr3, xq1 xq1Var, long j) {
        long jU0;
        this.a.i0(this.o);
        x();
        u();
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr2;
        this.s = meteringRectangleArr3;
        if (Q()) {
            this.g = true;
            this.l = false;
            this.m = false;
            jU0 = this.a.u0();
            W(null, true);
        } else {
            this.g = false;
            this.l = true;
            this.m = false;
            jU0 = this.a.u0();
        }
        this.h = 0;
        zq1 zq1Var = new zq1(this, I(), jU0);
        this.o = zq1Var;
        this.a.B(zq1Var);
        long j2 = this.k + 1;
        this.k = j2;
        ar1 ar1Var = new ar1(this, j2);
        ScheduledExecutorService scheduledExecutorService = this.c;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.j = scheduledExecutorService.schedule(ar1Var, j, timeUnit);
        if (xq1Var.e()) {
            this.i = this.c.schedule(new br1(this, j2), xq1Var.a(), timeUnit);
        }
    }

    public final void B(String str) {
        this.a.i0(this.o);
        iy$a iy_a = this.t;
        if (iy_a != null) {
            iy_a.f(new z30$a(str));
            this.t = null;
        }
    }

    public final void C(String str) {
        this.a.i0(this.p);
        iy$a iy_a = this.u;
        if (iy_a != null) {
            iy_a.f(new z30$a(str));
            this.u = null;
        }
    }

    public int D() {
        return this.n != 3 ? 4 : 3;
    }

    public final Rational E() {
        if (this.e != null) {
            return this.e;
        }
        Rect rectH = this.a.H();
        return new Rational(rectH.width(), rectH.height());
    }

    public final List H(List list, int i, Rational rational, Rect rect, int i2) {
        if (list.isEmpty() || i == 0) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        Rational rational2 = new Rational(rect.width(), rect.height());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ly2 ly2Var = (ly2) it.next();
            if (arrayList.size() == i) {
                break;
            }
            if (L(ly2Var)) {
                MeteringRectangle meteringRectangleG = G(ly2Var, F(ly2Var, rational2, rational, i2, this.f), rect);
                if (meteringRectangleG.getWidth() != 0 && meteringRectangleG.getHeight() != 0) {
                    arrayList.add(meteringRectangleG);
                }
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final boolean I() {
        return this.a.U(1) == 1;
    }

    public boolean J() {
        return this.v;
    }

    public boolean K(xq1 xq1Var) {
        Rect rectH = this.a.H();
        Rational rationalE = E();
        return (H(xq1Var.c(), this.a.N(), rationalE, rectH, 1).isEmpty() && H(xq1Var.b(), this.a.M(), rationalE, rectH, 2).isEmpty() && H(xq1Var.d(), this.a.O(), rationalE, rectH, 4).isEmpty()) ? false : true;
    }

    public void N(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
        if (this.d) {
            return;
        }
        t();
    }

    public void O(Rational rational) {
        this.e = rational;
    }

    public void P(int i) {
        this.n = i;
    }

    public final boolean Q() {
        return this.q.length > 0;
    }

    public yl2 R(xq1 xq1Var) {
        return S(xq1Var, 5000L);
    }

    public yl2 S(xq1 xq1Var, long j) {
        return iy.a(new ir1(this, xq1Var, j));
    }

    public void T(iy$a iy_a, xq1 xq1Var, long j) {
        if (!this.d) {
            iy_a.f(new z30$a("Camera is not active."));
            return;
        }
        Rect rectH = this.a.H();
        Rational rationalE = E();
        List listH = H(xq1Var.c(), this.a.N(), rationalE, rectH, 1);
        List listH2 = H(xq1Var.b(), this.a.M(), rationalE, rectH, 2);
        List listH3 = H(xq1Var.d(), this.a.O(), rationalE, rectH, 4);
        if (listH.isEmpty() && listH2.isEmpty() && listH3.isEmpty()) {
            iy_a.f(new IllegalArgumentException("None of the specified AF/AE/AWB MeteringPoints is supported on this camera."));
            return;
        }
        B("Cancelled by another startFocusAndMetering()");
        C("Cancelled by another startFocusAndMetering()");
        x();
        this.t = iy_a;
        MeteringRectangle[] meteringRectangleArr = x;
        A((MeteringRectangle[]) listH.toArray(meteringRectangleArr), (MeteringRectangle[]) listH2.toArray(meteringRectangleArr), (MeteringRectangle[]) listH3.toArray(meteringRectangleArr), xq1Var, j);
    }

    public yl2 U() {
        return iy.a(new er1(this));
    }

    public void V(iy$a iy_a) {
        wn2.a("FocusMeteringControl", "triggerAePrecapture");
        if (!this.d) {
            if (iy_a != null) {
                iy_a.f(new z30$a("Camera is not active."));
                return;
            }
            return;
        }
        o70$a o70_a = new o70$a();
        o70_a.t(this.n);
        o70_a.u(true);
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 1);
        o70_a.e(k20_a.c());
        o70_a.c(new nr1$b(this, iy_a));
        this.a.s0(Collections.singletonList(o70_a.h()));
    }

    public void W(iy$a iy_a, boolean z) {
        if (!this.d) {
            if (iy_a != null) {
                iy_a.f(new z30$a("Camera is not active."));
                return;
            }
            return;
        }
        o70$a o70_a = new o70$a();
        o70_a.t(this.n);
        o70_a.u(true);
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.CONTROL_AF_TRIGGER, 1);
        if (z) {
            k20_a.g(CaptureRequest.CONTROL_AE_MODE, Integer.valueOf(this.a.S(1)), bi0$c.HIGH_PRIORITY_REQUIRED);
        }
        o70_a.e(k20_a.c());
        o70_a.c(new nr1$a(this, iy_a));
        this.a.s0(Collections.singletonList(o70_a.h()));
    }

    public void p(k20$a k20_a) {
        int iD = this.g ? 1 : D();
        CaptureRequest$Key captureRequest$Key = CaptureRequest.CONTROL_AF_MODE;
        Object objValueOf = Integer.valueOf(this.a.U(iD));
        bi0$c bi0_c = bi0$c.REQUIRED;
        k20_a.g(captureRequest$Key, objValueOf, bi0_c);
        MeteringRectangle[] meteringRectangleArr = this.q;
        if (meteringRectangleArr.length != 0) {
            k20_a.g(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr, bi0_c);
        }
        MeteringRectangle[] meteringRectangleArr2 = this.r;
        if (meteringRectangleArr2.length != 0) {
            k20_a.g(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr2, bi0_c);
        }
        MeteringRectangle[] meteringRectangleArr3 = this.s;
        if (meteringRectangleArr3.length != 0) {
            k20_a.g(CaptureRequest.CONTROL_AWB_REGIONS, meteringRectangleArr3, bi0_c);
        }
    }

    public void q(boolean z, boolean z2) {
        if (this.d) {
            o70$a o70_a = new o70$a();
            o70_a.u(true);
            o70_a.t(this.n);
            k20$a k20_a = new k20$a();
            if (z) {
                k20_a.f(CaptureRequest.CONTROL_AF_TRIGGER, 2);
            }
            if (z2) {
                k20_a.f(CaptureRequest.CONTROL_AE_PRECAPTURE_TRIGGER, 2);
            }
            o70_a.e(k20_a.c());
            this.a.s0(Collections.singletonList(o70_a.h()));
        }
    }

    public yl2 r() {
        return iy.a(new jr1(this));
    }

    public void s(iy$a iy_a) {
        C("Cancelled by another cancelFocusAndMetering()");
        B("Cancelled by cancelFocusAndMetering()");
        this.u = iy_a;
        x();
        u();
        if (Q()) {
            q(true, false);
        }
        MeteringRectangle[] meteringRectangleArr = x;
        this.q = meteringRectangleArr;
        this.r = meteringRectangleArr;
        this.s = meteringRectangleArr;
        this.g = false;
        long jU0 = this.a.u0();
        if (this.u != null) {
            mr1 mr1Var = new mr1(this, this.a.U(D()), jU0);
            this.p = mr1Var;
            this.a.B(mr1Var);
        }
    }

    public void t() {
        s(null);
    }

    public final void u() {
        ScheduledFuture scheduledFuture = this.j;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.j = null;
        }
    }

    public void v(boolean z) {
        u();
        iy$a iy_a = this.t;
        if (iy_a != null) {
            iy_a.c(or1.a(z));
            this.t = null;
        }
    }

    public final void w() {
        iy$a iy_a = this.u;
        if (iy_a != null) {
            iy_a.c(null);
            this.u = null;
        }
    }

    public final void x() {
        ScheduledFuture scheduledFuture = this.i;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            this.i = null;
        }
    }

    public yl2 y(boolean z) {
        return this.a.S(5) != 5 ? vw1.p(null) : iy.a(new yq1(this, z));
    }

    public final void z(iy$a iy_a) {
        if (this.d) {
            hr1 hr1Var = new hr1(this, this.a.u0(), iy_a);
            this.w = hr1Var;
            this.a.B(hr1Var);
        } else if (iy_a != null) {
            iy_a.f(new z30$a("Camera is not active."));
        }
    }
}
