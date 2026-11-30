package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice$StateCallback;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Rational;
import android.util.Size;
import android.view.Surface;
import androidx.camera.camera2.internal.compat.quirk.LegacyCameraSurfaceCleanupQuirk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l00 implements b50 {
    public boolean A;
    public boolean B;
    public qy2 C;
    public final t80 D;
    public final lu4$b E;
    public final Set F;
    public u30 G;
    public final Object H;
    public boolean I;
    public final o21 J;
    public final r30 K;
    public final r51 L;
    public final ns4 M;
    public final l00$h N;
    public final i75 a;
    public final d50 b;
    public final Executor c;
    public final ScheduledExecutorService d;
    public volatile l00$i e = l00$i.INITIALIZED;
    public final km2 f;
    public final e60 g;
    public final mz h;
    public final l00$j i;
    public final s00 j;
    public CameraDevice k;
    public int l;
    public q80 m;
    public final AtomicInteger n;
    public yl2 o;
    public iy$a p;
    public final Map q;
    public int r;
    public final l00$e s;
    public final l00$f t;
    public final c40 u;
    public final h60 v;
    public final a70 w;
    public final boolean x;
    public final boolean y;
    public boolean z;

    public l00(Context context, d50 d50Var, String str, s00 s00Var, c40 c40Var, h60 h60Var, Executor executor, Handler handler, o21 o21Var, long j, a70 a70Var) throws l60 {
        km2 km2Var = new km2();
        this.f = km2Var;
        this.l = 0;
        this.n = new AtomicInteger(0);
        this.q = new LinkedHashMap();
        this.r = 0;
        this.z = false;
        this.A = false;
        this.B = true;
        this.F = new HashSet();
        this.G = x30.a();
        this.H = new Object();
        this.I = false;
        this.N = new l00$h(this, null);
        this.b = d50Var;
        this.u = c40Var;
        this.v = h60Var;
        ScheduledExecutorService scheduledExecutorServiceD = b70.d(handler);
        this.d = scheduledExecutorServiceD;
        Executor executorE = b70.e(executor);
        this.c = executorE;
        this.i = new l00$j(this, executorE, scheduledExecutorServiceD, j);
        this.a = new i75(str);
        km2Var.h(b50$a.CLOSED);
        e60 e60Var = new e60(h60Var);
        this.g = e60Var;
        t80 t80Var = new t80(executorE);
        this.D = t80Var;
        this.J = o21Var;
        this.w = a70Var;
        try {
            r30 r30VarC = d50Var.c(str);
            this.K = r30VarC;
            mz mzVar = new mz(r30VarC, scheduledExecutorServiceD, executorE, new l00$g(this), s00Var.o());
            this.h = mzVar;
            this.j = s00Var;
            s00Var.C(mzVar);
            s00Var.F(e60Var.a());
            this.L = r51.a(r30VarC);
            this.m = p0();
            this.E = new lu4$b(executorE, scheduledExecutorServiceD, handler, t80Var, s00Var.o(), c11.c());
            this.x = kc0.a(s00Var.o());
            this.y = s00Var.o().a(LegacyCameraSurfaceCleanupQuirk.class);
            l00$e l00_e = new l00$e(this, str);
            this.s = l00_e;
            l00$f l00_f = new l00$f(this);
            this.t = l00_f;
            h60Var.g(this, executorE, l00_f, l00_e);
            d50Var.g(executorE, l00_e);
            this.M = new ns4(context, str, d50Var, new l00$a(this), vh1.b);
        } catch (s20 e) {
            throw m60.a(e);
        }
    }

    public static /* synthetic */ void A(l00 l00Var, boolean z) {
        l00Var.I = z;
        if (z) {
            if (l00Var.e == l00$i.PENDING_OPEN || l00Var.e == l00$i.OPENING_WITH_ERROR) {
                l00Var.K0(false);
            }
        }
    }

    public static /* synthetic */ void B(mf4$d mf4_d, mf4 mf4Var) {
        mf4_d.a(mf4Var, mf4$g.SESSION_ERROR_SURFACE_NEEDS_RESET);
    }

    public static /* synthetic */ void C(l00 l00Var, iy$a iy_a) {
        iy_a.c(Boolean.valueOf(l00Var.k0()));
    }

    public static /* synthetic */ void D(l00 l00Var, String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        l00Var.getClass();
        l00Var.Z("Use case " + str + " ACTIVE");
        l00Var.a.q(str, mf4Var, j75Var, nn4Var, list);
        l00Var.a.u(str, mf4Var, j75Var, nn4Var, list);
        l00Var.M0();
    }

    public static /* synthetic */ void E(l00 l00Var, String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        l00Var.getClass();
        l00Var.Z("Use case " + str + " RESET");
        l00Var.a.u(str, mf4Var, j75Var, nn4Var, list);
        l00Var.S();
        l00Var.A0(false);
        l00Var.M0();
        if (l00Var.e == l00$i.OPENED) {
            l00Var.u0();
        }
    }

    public static /* synthetic */ Object F(l00 l00Var, iy$a iy_a) {
        l00Var.c.execute(new xz(l00Var, iy_a));
        return "Release[request=" + l00Var.n.getAndIncrement() + "]";
    }

    public static /* synthetic */ void G(l00 l00Var, iy$a iy_a) {
        vw1.t(l00Var.x0(), iy_a);
    }

    public static /* synthetic */ void H(l00 l00Var) {
        l00Var.Z("Camera is removed. Updating state and cleaning up.");
        l00$i l00_i = l00Var.e;
        l00$i l00_i2 = l00$i.RELEASING;
        if (l00_i == l00_i2 || l00Var.e == l00$i.RELEASED) {
            return;
        }
        d60$b d60_bA = d60$b.a(8);
        l00Var.g.c(b50$a.CLOSED, d60_bA);
        l00Var.D0(l00_i2, d60_bA);
        l00Var.i.a();
        l00Var.N.a();
        if (l00Var.k != null) {
            l00Var.U(false);
        } else {
            l00Var.c0();
        }
    }

    public static /* synthetic */ void I(l00 l00Var, List list) {
        l00Var.J0(list);
    }

    public static /* synthetic */ void J(l00 l00Var, List list) {
        l00Var.getClass();
        try {
            l00Var.I0(list);
        } finally {
            l00Var.h.D();
        }
    }

    public static /* synthetic */ Object K(l00 l00Var, iy$a iy_a) {
        hw3.j(l00Var.p == null, "Camera can only be released once, so release completer should be null on creation.");
        l00Var.p = iy_a;
        return "Release[camera=" + l00Var + "]";
    }

    public static /* synthetic */ ScheduledExecutorService L(l00 l00Var) {
        return l00Var.d;
    }

    public static /* synthetic */ Executor M(l00 l00Var) {
        return l00Var.c;
    }

    public static /* synthetic */ l00$j N(l00 l00Var) {
        return l00Var.i;
    }

    public static /* synthetic */ void O(l00 l00Var) {
        l00Var.X();
    }

    public static /* synthetic */ l00$h P(l00 l00Var) {
        return l00Var.N;
    }

    public static /* synthetic */ yl2 Q(l00 l00Var, CameraDevice cameraDevice) {
        return l00Var.W(cameraDevice);
    }

    public static List e0(c75 c75Var) {
        if (c75Var.i() == null) {
            return null;
        }
        return jn4.m0(c75Var);
    }

    public static String f0(int i) {
        if (i == 0) {
            return "ERROR_NONE";
        }
        if (i == 1) {
            return "ERROR_CAMERA_IN_USE";
        }
        if (i == 2) {
            return "ERROR_MAX_CAMERAS_IN_USE";
        }
        if (i == 3) {
            return "ERROR_CAMERA_DISABLED";
        }
        if (i != 4) {
            return i != 5 ? "UNKNOWN ERROR" : "ERROR_CAMERA_SERVICE";
        }
        return "ERROR_CAMERA_DEVICE";
    }

    public static String g0(qy2 qy2Var) {
        return qy2Var.f() + qy2Var.hashCode();
    }

    public static String i0(c75 c75Var) {
        return c75Var.r() + c75Var.hashCode();
    }

    public static /* synthetic */ Object s(l00 l00Var, iy$a iy_a) {
        l00Var.getClass();
        try {
            ArrayList arrayList = new ArrayList(l00Var.a.g().c().c());
            arrayList.add(l00Var.D.c());
            arrayList.add(new l00$b(l00Var, iy_a));
            l00Var.b.f(l00Var.j.g(), l00Var.c, l40.a(arrayList));
            return "configAndCloseTask";
        } catch (RuntimeException | s20 e) {
            l00Var.a0("Unable to open camera for configAndClose: " + e.getMessage(), e);
            iy_a.f(e);
            return "configAndCloseTask";
        }
    }

    public static /* synthetic */ Object t(l00 l00Var, iy$a iy_a) {
        l00Var.getClass();
        try {
            l00Var.c.execute(new sz(l00Var, iy_a));
            return "isMeteringRepeatingAttached";
        } catch (RejectedExecutionException unused) {
            iy_a.f(new RuntimeException("Unable to check if MeteringRepeating is attached. Camera executor shut down."));
            return "isMeteringRepeatingAttached";
        }
    }

    public static /* synthetic */ void u(l00 l00Var) {
        if (l00Var.j0()) {
            l00Var.B0(g0(l00Var.C), l00Var.C.h(), l00Var.C.i(), null, Collections.singletonList(k75$b.METERING_REPEATING));
        }
    }

    public static /* synthetic */ void v(l00 l00Var) {
        l00Var.A = false;
        l00Var.z = false;
        l00Var.Z("OpenCameraConfigAndClose is done, state: " + l00Var.e);
        int iOrdinal = l00Var.e.ordinal();
        if (iOrdinal == 1 || iOrdinal == 5) {
            hw3.i(l00Var.n0());
            l00Var.c0();
            return;
        }
        if (iOrdinal != 7) {
            l00Var.Z("OpenCameraConfigAndClose finished while in state: " + l00Var.e);
        } else {
            if (l00Var.l == 0) {
                l00Var.L0(false);
                return;
            }
            l00Var.Z("OpenCameraConfigAndClose in error: " + f0(l00Var.l));
            l00Var.i.e();
        }
    }

    public static /* synthetic */ void w(Surface surface, SurfaceTexture surfaceTexture) {
        surface.release();
        surfaceTexture.release();
    }

    public static /* synthetic */ void x(l00 l00Var, String str) {
        l00Var.getClass();
        l00Var.Z("Use case " + str + " INACTIVE");
        l00Var.a.t(str);
        l00Var.M0();
    }

    public static /* synthetic */ void y(l00 l00Var, String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        l00Var.getClass();
        l00Var.Z("Use case " + str + " UPDATED");
        l00Var.a.u(str, mf4Var, j75Var, nn4Var, list);
        l00Var.M0();
    }

    public static /* synthetic */ yl2 z(p80 p80Var, zw0 zw0Var, Void r2) {
        p80Var.close();
        zw0Var.d();
        return p80Var.e(false);
    }

    public void A0(boolean z) {
        hw3.i(this.m != null);
        Z("Resetting Capture Session");
        q80 q80Var = this.m;
        mf4 mf4VarG = q80Var.g();
        List listF = q80Var.f();
        q80 q80VarP0 = p0();
        this.m = q80VarP0;
        q80VarP0.h(mf4VarG);
        this.m.a(listF);
        if (this.e.ordinal() != 9) {
            Z("Skipping Capture Session state check due to current camera state: " + this.e + " and previous session status: " + q80Var.b());
        } else if (this.x && q80Var.b()) {
            Z("Close camera before creating new session");
            C0(l00$i.REOPENING_QUIRK);
        }
        if (this.y && q80Var.b()) {
            Z("ConfigAndClose is required when close the camera.");
            this.z = true;
        }
        y0(q80Var, z);
    }

    public final void B0(String str, mf4 mf4Var, j75 j75Var, nn4 nn4Var, List list) {
        this.c.execute(new k00(this, str, mf4Var, j75Var, nn4Var, list));
    }

    public void C0(l00$i l00_i) {
        D0(l00_i, null);
    }

    public void D0(l00$i l00_i, d60$b d60_b) {
        E0(l00_i, d60_b, true);
    }

    public void E0(l00$i l00_i, d60$b d60_b, boolean z) {
        b50$a b50_a;
        Z("Transitioning camera internal state: " + this.e + " --> " + l00_i);
        H0(l00_i, d60_b);
        this.e = l00_i;
        switch (l00_i.ordinal()) {
            case 0:
                b50_a = b50$a.RELEASED;
                break;
            case 1:
                b50_a = b50$a.RELEASING;
                break;
            case 2:
                b50_a = b50$a.CLOSED;
                break;
            case 3:
                b50_a = b50$a.PENDING_OPEN;
                break;
            case 4:
            case 5:
            case 6:
                b50_a = b50$a.CLOSING;
                break;
            case 7:
            case 8:
                b50_a = b50$a.OPENING;
                break;
            case 9:
                b50_a = b50$a.OPEN;
                break;
            case 10:
                b50_a = b50$a.CONFIGURED;
                break;
            default:
                qh4.a("Unknown state: ", l00_i);
                return;
        }
        this.v.e(this, b50_a, z);
        this.f.h(b50_a);
        this.g.c(b50_a, d60_b);
    }

    public void F0(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o70 o70Var = (o70) it.next();
            o70$a o70_aJ = o70$a.j(o70Var);
            if (o70Var.k() == 5 && o70Var.d() != null) {
                o70_aJ.n(o70Var.d());
            }
            if (!o70Var.i().isEmpty() || !o70Var.m() || T(o70_aJ)) {
                arrayList.add(o70_aJ.h());
            }
        }
        Z("Issue capture request");
        this.m.a(arrayList);
    }

    public final Collection G0(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(l00$k.b((c75) it.next(), this.B));
        }
        return arrayList;
    }

    public void H0(l00$i l00_i, d60$b d60_b) {
        if (v15.c()) {
            v15.d("CX:C2State[" + this + "]", l00_i.ordinal());
            if (d60_b != null) {
                this.r++;
            }
            if (this.r > 0) {
                v15.d("CX:C2StateErrorCode[" + this + "]", d60_b != null ? d60_b.d() : 0);
            }
        }
    }

    public final void I0(Collection collection) {
        Size sizeF;
        boolean zIsEmpty = this.a.h().isEmpty();
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        Rational rational = null;
        while (it.hasNext()) {
            l00$k l00_k = (l00$k) it.next();
            if (!this.a.o(l00_k.h())) {
                this.a.r(l00_k.h(), l00_k.d(), l00_k.g(), l00_k.e(), l00_k.c());
                arrayList.add(l00_k.h());
                if (l00_k.i() == ww3.class && (sizeF = l00_k.f()) != null) {
                    rational = new Rational(sizeF.getWidth(), sizeF.getHeight());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Z("Use cases [" + TextUtils.join(", ", arrayList) + "] now ATTACHED");
        if (zIsEmpty) {
            this.h.m0(true);
            this.h.a0();
        }
        S();
        O0();
        N0();
        M0();
        A0(false);
        if (this.e == l00$i.OPENED) {
            u0();
        } else {
            v0();
        }
        if (rational != null) {
            this.h.p0(rational);
        }
    }

    public final void J0(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            l00$k l00_k = (l00$k) it.next();
            if (this.a.o(l00_k.h())) {
                this.a.p(l00_k.h());
                arrayList.add(l00_k.h());
                if (l00_k.i() == ww3.class) {
                    z = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Z("Use cases [" + TextUtils.join(", ", arrayList) + "] now DETACHED for camera");
        if (z) {
            this.h.p0(null);
        }
        S();
        if (this.a.i().isEmpty()) {
            this.h.r0(false);
            this.h.o0(false);
        } else {
            O0();
            N0();
        }
        if (this.a.h().isEmpty()) {
            this.h.D();
            A0(false);
            this.h.m0(false);
            this.m = p0();
            V();
            return;
        }
        M0();
        A0(false);
        if (this.e == l00$i.OPENED) {
            u0();
        }
    }

    public void K0(boolean z) {
        Z("Attempting to force open the camera.");
        if (this.v.i(this)) {
            t0(z);
        } else {
            Z("No cameras available. Waiting for available camera before opening camera.");
            C0(l00$i.PENDING_OPEN);
        }
    }

    public void L0(boolean z) {
        Z("Attempting to open the camera.");
        if (this.s.b() && this.v.i(this)) {
            t0(z);
        } else {
            Z("No cameras available. Waiting for available camera before opening camera.");
            C0(l00$i.PENDING_OPEN);
        }
    }

    public void M0() {
        mf4$h mf4_hE = this.a.e();
        if (!mf4_hE.f()) {
            this.h.l0();
            this.m.h(this.h.Q());
            return;
        }
        this.h.q0(mf4_hE.c().p());
        mf4_hE.b(this.h.Q());
        this.m.h(mf4_hE.c());
    }

    public final void N0() {
        if (this.j.B()) {
            mf4$h mf4_hE = this.a.e();
            if (mf4_hE.f()) {
                int iIntValue = ((Integer) mf4_hE.c().e().getUpper()).intValue();
                mz mzVar = this.h;
                if (iIntValue > 30) {
                    mzVar.o0(true);
                } else {
                    mzVar.o0(false);
                }
            }
        }
    }

    public final void O0() {
        Iterator it = this.a.i().iterator();
        boolean zN = false;
        while (it.hasNext()) {
            zN |= ((j75) it.next()).N(false);
        }
        this.h.r0(zN);
    }

    public final void R() {
        qy2 qy2Var = this.C;
        if (qy2Var != null) {
            String strG0 = g0(qy2Var);
            i75 i75Var = this.a;
            mf4 mf4VarH = this.C.h();
            j75 j75VarI = this.C.i();
            k75$b k75_b = k75$b.METERING_REPEATING;
            i75Var.r(strG0, mf4VarH, j75VarI, null, Collections.singletonList(k75_b));
            this.a.q(strG0, this.C.h(), this.C.i(), null, Collections.singletonList(k75_b));
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    public final void S() {
        mf4 mf4VarC = this.a.g().c();
        int size = mf4VarC.k().i().size();
        int size2 = mf4VarC.o().size();
        boolean z = false;
        if (k0()) {
            boolean z2 = size != 1 || size2 == 1;
            if (z2 || m0(this.C)) {
                z0();
                if (z2) {
                    z = true;
                }
            } else {
                z = true;
            }
        } else if (size != 0 || size2 <= 0) {
            z = true;
        } else {
            qy2 qy2Var = this.C;
            if (qy2Var == null) {
                qy2Var = new qy2(this.j.y(), this.J, new wz(this));
                this.C = qy2Var;
            }
            if (!m0(qy2Var)) {
                R();
                z = true;
            }
        }
        this.h.n0(z);
        if (z) {
            return;
        }
        wn2.c("Camera2CameraImpl", "The repeating surface is missing, CameraControl and ImageCapture may encounter issues due to the absence of repeating surface. Please add a UseCase (Preview or ImageAnalysis) that can provide a repeating surface for CameraControl and ImageCapture to function properly.");
    }

    public final boolean T(o70$a o70_a) {
        if (!o70_a.l().isEmpty()) {
            wn2.l("Camera2CameraImpl", "The capture config builder already has surface inside.");
            return false;
        }
        Iterator it = this.a.f().iterator();
        while (it.hasNext()) {
            o70 o70VarK = ((mf4) it.next()).k();
            List listI = o70VarK.i();
            if (!listI.isEmpty()) {
                if (o70VarK.h() != 0) {
                    o70_a.s(o70VarK.h());
                }
                if (o70VarK.l() != 0) {
                    o70_a.v(o70VarK.l());
                }
                Iterator it2 = listI.iterator();
                while (it2.hasNext()) {
                    o70_a.f((zw0) it2.next());
                }
            }
        }
        if (!o70_a.l().isEmpty()) {
            return true;
        }
        wn2.l("Camera2CameraImpl", "Unable to find a repeating surface to attach to CaptureConfig");
        return false;
    }

    public void U(boolean z) {
        hw3.j(this.e == l00$i.CLOSING || this.e == l00$i.RELEASING || (this.e == l00$i.REOPENING && this.l != 0), "closeCamera should only be called in a CLOSING, RELEASING or REOPENING (with error) state. Current state: " + this.e + " (error: " + f0(this.l) + ")");
        A0(z);
        this.m.c();
    }

    public final void V() {
        Z("Closing camera.");
        boolean z = true;
        switch (this.e.ordinal()) {
            case 3:
            case 4:
                hw3.i(this.k == null);
                C0(l00$i.INITIALIZED);
                break;
            case 5:
            default:
                Z("close() ignored due to being in state: " + this.e);
                break;
            case 6:
            case 7:
            case 8:
                if (!this.i.a() && !this.N.c()) {
                    z = false;
                }
                this.N.a();
                C0(l00$i.CLOSING);
                if (z) {
                    hw3.i(n0());
                    X();
                }
                break;
            case 9:
            case 10:
                C0(l00$i.CLOSING);
                U(false);
                break;
        }
    }

    public final yl2 W(CameraDevice cameraDevice) {
        p80 p80Var = new p80(this.L);
        SurfaceTexture surfaceTexture = new SurfaceTexture(0);
        surfaceTexture.setDefaultBufferSize(640, 480);
        Surface surface = new Surface(surfaceTexture);
        d82 d82Var = new d82(surface);
        d82Var.k().a(new a00(surface, surfaceTexture), b70.a());
        mf4$b mf4_b = new mf4$b();
        mf4_b.h(d82Var);
        mf4_b.z(1);
        Z("Start configAndClose.");
        return lw1.b(vw1.z(p80Var.d(mf4_b.p(), cameraDevice, this.E.a()))).f(new b00(p80Var, d82Var), this.c);
    }

    public final void X() {
        hw3.i(this.e == l00$i.RELEASING || this.e == l00$i.CLOSING);
        hw3.i(this.q.isEmpty());
        if (!this.z) {
            c0();
            return;
        }
        if (this.A) {
            Z("Ignored since configAndClose is processing");
            return;
        }
        if (!this.s.b()) {
            this.z = false;
            c0();
            Z("Ignore configAndClose and finish the close flow directly since camera is unavailable.");
        } else {
            Z("Open camera to configAndClose");
            yl2 yl2VarS0 = s0();
            this.A = true;
            yl2VarS0.a(new c00(this), this.c);
        }
    }

    public final CameraDevice$StateCallback Y() {
        ArrayList arrayList = new ArrayList(this.a.g().c().c());
        arrayList.add(this.D.c());
        arrayList.add(this.i);
        return l40.a(arrayList);
    }

    public void Z(String str) {
        a0(str, null);
    }

    public final void a0(String str, Throwable th) {
        wn2.b("Camera2CameraImpl", String.format("{%s} %s", toString(), str), th);
    }

    public mf4 b0(zw0 zw0Var) {
        for (mf4 mf4Var : this.a.h()) {
            if (mf4Var.o().contains(zw0Var)) {
                return mf4Var;
            }
        }
        return null;
    }

    @Override // defpackage.b50
    public gi3 c() {
        return this.f;
    }

    public void c0() {
        hw3.i(this.e == l00$i.RELEASING || this.e == l00$i.CLOSING);
        hw3.i(this.q.isEmpty());
        this.k = null;
        if (this.e == l00$i.CLOSING) {
            C0(l00$i.INITIALIZED);
            return;
        }
        this.b.h(this.s);
        C0(l00$i.RELEASED);
        iy$a iy_a = this.p;
        if (iy_a != null) {
            iy_a.c(null);
            this.p = null;
        }
    }

    @Override // defpackage.b50
    public void d(u30 u30Var) {
        if (u30Var == null) {
            u30Var = x30.a();
        }
        u30Var.d0(null);
        this.G = u30Var;
        synchronized (this.H) {
        }
    }

    public final int d0() {
        synchronized (this.H) {
            try {
                return this.u.e() == 2 ? 1 : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c75$c
    public void e(c75 c75Var) {
        hw3.g(c75Var);
        B0(i0(c75Var), this.B ? c75Var.z() : c75Var.x(), c75Var.l(), c75Var.g(), e0(c75Var));
    }

    @Override // defpackage.c75$c
    public void f(c75 c75Var) {
        hw3.g(c75Var);
        this.c.execute(new g00(this, i0(c75Var), this.B ? c75Var.z() : c75Var.x(), c75Var.l(), c75Var.g(), e0(c75Var)));
    }

    @Override // defpackage.b50
    public a40 g() {
        return this.h;
    }

    @Override // defpackage.b50
    public u30 h() {
        return this.G;
    }

    public final yl2 h0() {
        yl2 yl2Var = this.o;
        if (yl2Var != null) {
            return yl2Var;
        }
        if (this.e != l00$i.RELEASED) {
            yl2 yl2VarA = iy.a(new yz(this));
            this.o = yl2VarA;
            return yl2VarA;
        }
        yl2 yl2VarP = vw1.p(null);
        this.o = yl2VarP;
        return yl2VarP;
    }

    @Override // defpackage.b50
    public void i(boolean z) {
        this.c.execute(new tz(this, z));
    }

    @Override // defpackage.b50
    public void j(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        this.h.a0();
        q0(new ArrayList(arrayList));
        try {
            this.c.execute(new d00(this, new ArrayList(G0(arrayList))));
        } catch (RejectedExecutionException e) {
            a0("Unable to attach use cases.", e);
            this.h.D();
        }
    }

    public boolean j0() {
        try {
            return ((Boolean) iy.a(new zz(this)).get()).booleanValue();
        } catch (InterruptedException | ExecutionException e) {
            uy4.a("Unable to check if MeteringRepeating is attached.", e);
            return false;
        }
    }

    @Override // defpackage.b50
    public void k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection);
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(G0(arrayList));
        r0(new ArrayList(arrayList));
        this.c.execute(new j00(this, arrayList2));
    }

    public final boolean k0() {
        qy2 qy2Var = this.C;
        if (qy2Var == null) {
            return false;
        }
        return this.a.o(g0(qy2Var));
    }

    @Override // defpackage.b50
    public w40 l() {
        return this.j;
    }

    public final boolean l0() {
        a70 a70Var = this.w;
        return (a70Var == null || a70Var.o0()) ? false : true;
    }

    public final boolean m0(qy2 qy2Var) {
        hw3.g(qy2Var);
        return !o0(qy2Var) || l0();
    }

    @Override // defpackage.c75$c
    public void n(c75 c75Var) {
        hw3.g(c75Var);
        this.c.execute(new e00(this, i0(c75Var), this.B ? c75Var.z() : c75Var.x(), c75Var.l(), c75Var.g(), e0(c75Var)));
    }

    public boolean n0() {
        return this.q.isEmpty();
    }

    @Override // defpackage.b50
    public void o() {
        this.c.execute(new uz(this));
    }

    public final boolean o0(qy2 qy2Var) {
        ArrayList arrayList = new ArrayList();
        int iD0 = d0();
        for (i75$b i75_b : this.a.j()) {
            if (i75_b.c() == null || i75_b.c().get(0) != k75$b.METERING_REPEATING) {
                if (i75_b.e() == null || i75_b.c() == null) {
                    wn2.l("Camera2CameraImpl", "Invalid stream spec or capture types in " + i75_b);
                    return false;
                }
                mf4 mf4VarD = i75_b.d();
                j75 j75VarF = i75_b.f();
                for (zw0 zw0Var : mf4VarD.o()) {
                    arrayList.add(ff.a(this.M.a0(iD0, j75VarF.o(), zw0Var.h(), j75VarF.R()), j75VarF.o(), zw0Var.h(), i75_b.e().b(), i75_b.c(), i75_b.e().d(), i75_b.e().g(), i75_b.e().c(), j75VarF.C()));
                }
            }
        }
        hw3.g(qy2Var);
        HashMap map = new HashMap();
        map.put(qy2Var.i(), Collections.singletonList(qy2Var.e()));
        try {
            this.M.K(iD0, arrayList, map, false, false, false, false);
            Z("Surface combination with metering repeating supported!");
            return true;
        } catch (IllegalArgumentException e) {
            a0("Surface combination with metering repeating  not supported!", e);
            return false;
        }
    }

    public final q80 p0() {
        p80 p80Var;
        synchronized (this.H) {
            a70 a70Var = this.w;
            if (a70Var != null) {
                e20.a(a70Var);
            }
            p80Var = new p80(this.L, this.j.o(), null);
        }
        return p80Var;
    }

    @Override // defpackage.b50
    public void q(boolean z) {
        this.B = z;
    }

    public final void q0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            String strI0 = i0(c75Var);
            if (!this.F.contains(strI0)) {
                this.F.add(strI0);
                c75Var.Q();
                c75Var.O();
            }
        }
    }

    @Override // defpackage.c75$c
    public void r(c75 c75Var) {
        hw3.g(c75Var);
        this.c.execute(new f00(this, i0(c75Var)));
    }

    public final void r0(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c75 c75Var = (c75) it.next();
            String strI0 = i0(c75Var);
            if (this.F.contains(strI0)) {
                c75Var.R();
                this.F.remove(strI0);
            }
        }
    }

    @Override // defpackage.b50
    public yl2 release() {
        return iy.a(new h00(this));
    }

    public final yl2 s0() {
        return iy.a(new vz(this));
    }

    public final void t0(boolean z) {
        if (!z) {
            this.i.d();
        }
        this.i.a();
        this.N.a();
        Z("Opening camera.");
        C0(l00$i.OPENING);
        try {
            this.b.f(this.j.g(), this.c, Y());
        } catch (SecurityException e) {
            Z("Unable to open camera due to " + e.getMessage());
            C0(l00$i.REOPENING);
            this.i.e();
        } catch (RuntimeException e2) {
            a0("Unexpected error occurred when opening camera.", e2);
            D0(l00$i.OPENING_WITH_ERROR, d60$b.a(6));
        } catch (s20 e3) {
            Z("Unable to open camera due to " + e3.getMessage());
            if (e3.getReason() != 10001) {
                this.N.d();
            } else {
                D0(l00$i.INITIALIZED, d60$b.b(7, e3));
            }
        }
    }

    public String toString() {
        return String.format(Locale.US, "Camera@%x[id=%s]", Integer.valueOf(hashCode()), this.j.g());
    }

    public void u0() {
        hw3.i(this.e == l00$i.OPENED);
        mf4$h mf4_hG = this.a.g();
        if (!mf4_hG.f()) {
            Z("Unable to create capture session due to conflicting configurations");
            return;
        }
        if (!this.v.j(this.k.getId(), this.u.d(this.k.getId()))) {
            Z("Unable to create capture session in camera operating mode = " + this.u.e());
        } else {
            HashMap map = new HashMap();
            tn4.m(this.a.h(), this.a.i(), map);
            this.m.i(map);
            q80 q80Var = this.m;
            vw1.j(q80Var.d(mf4_hG.c(), (CameraDevice) hw3.g(this.k), this.E.a()), new l00$d(this, q80Var), this.c);
        }
    }

    public final void v0() {
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            K0(false);
            return;
        }
        if (iOrdinal != 5) {
            Z("open() ignored due to being in state: " + this.e);
            return;
        }
        C0(l00$i.REOPENING);
        if (n0() || this.A || this.l != 0) {
            return;
        }
        hw3.j(this.k != null, "Camera Device should be open if session close is not complete");
        C0(l00$i.OPENED);
        u0();
    }

    public void w0(mf4 mf4Var) {
        ScheduledExecutorService scheduledExecutorServiceC = b70.c();
        mf4$d mf4_dD = mf4Var.d();
        if (mf4_dD != null) {
            a0("Posting surface closed", new Throwable());
            scheduledExecutorServiceC.execute(new i00(mf4_dD, mf4Var));
        }
    }

    public final yl2 x0() {
        yl2 yl2VarH0 = h0();
        boolean z = true;
        switch (this.e.ordinal()) {
            case 1:
            case 5:
            case 6:
            case 7:
            case 8:
                if (!this.i.a() && !this.N.c()) {
                    z = false;
                }
                this.N.a();
                C0(l00$i.RELEASING);
                if (z) {
                    hw3.i(n0());
                    X();
                }
                break;
            case 2:
            case 3:
            case 4:
                hw3.i(this.k == null);
                C0(l00$i.RELEASING);
                hw3.i(n0());
                X();
                break;
            case 9:
            case 10:
                C0(l00$i.RELEASING);
                U(false);
                break;
            default:
                Z("release() ignored due to being in state: " + this.e);
                break;
        }
        return yl2VarH0;
    }

    public yl2 y0(q80 q80Var, boolean z) {
        q80Var.close();
        yl2 yl2VarE = q80Var.e(z);
        Z("Releasing session in state " + this.e.name());
        this.q.put(q80Var, yl2VarE);
        vw1.j(yl2VarE, new l00$c(this, q80Var), b70.a());
        return yl2VarE;
    }

    public final void z0() {
        if (this.C != null) {
            this.a.s(this.C.f() + this.C.hashCode());
            this.a.t(this.C.f() + this.C.hashCode());
            this.C.c();
            this.C = null;
        }
    }
}
