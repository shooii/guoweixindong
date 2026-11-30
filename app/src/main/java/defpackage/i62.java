package defpackage;

import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.util.Rational;
import android.util.Size;
import androidx.camera.core.c;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i62 extends c75 {
    public static final i62$c D = new i62$c();
    public static final ta1 E = new ta1();
    public sv4 A;
    public mf4$c B;
    public final l62 C;
    public final n72$a r;
    public final int s;
    public final AtomicReference t;
    public final int u;
    public int v;
    public Rational w;
    public sd4 x;
    public mf4$b y;
    public z62 z;

    public i62(k62 k62Var) {
        super(k62Var);
        this.r = new f62();
        this.t = new AtomicReference(null);
        this.v = -1;
        this.w = null;
        this.C = new i62$a(this);
        k62 k62Var2 = (k62) l();
        if (k62Var2.e(k62.P)) {
            this.s = k62Var2.f0();
        } else {
            this.s = 1;
        }
        this.u = k62Var2.h0(0);
        this.x = sd4.f(k62Var2.l0());
    }

    public static boolean A0(List list, int i) {
        if (list == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean B0(d33 d33Var) {
        return Objects.equals(d33Var.b(k62.T, null), 2);
    }

    public static boolean C0(d33 d33Var) {
        return Objects.equals(d33Var.b(k62.T, null), 3);
    }

    public static boolean D0(d33 d33Var) {
        return Objects.equals(d33Var.b(k62.T, null), 1);
    }

    public static /* synthetic */ void e0(i62 i62Var, mf4 mf4Var, mf4$g mf4_g) {
        if (i62Var.i() == null) {
            return;
        }
        i62Var.A.pause();
        i62Var.p0(true);
        mf4$b mf4_bQ0 = i62Var.q0(i62Var.k(), (k62) i62Var.l(), (nn4) hw3.g(i62Var.g()));
        i62Var.y = mf4_bQ0;
        i62Var.b0(c62.a(mf4_bQ0.p()));
        i62Var.L();
        i62Var.A.resume();
    }

    public static /* synthetic */ void f0(n72 n72Var) {
        try {
            c cVarB = n72Var.b();
            try {
                Objects.toString(cVarB);
                if (cVarB != null) {
                    cVarB.close();
                }
            } catch (Throwable th) {
                if (cVarB != null) {
                    try {
                        cVarB.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (IllegalStateException e) {
            Log.e("ImageCapture", "Failed to acquire latest image.", e);
        }
    }

    public static /* synthetic */ void g0(i62 i62Var, Executor executor, i62$e i62_e) {
        i62Var.M0(executor, i62_e);
    }

    public static /* synthetic */ Void h0(List list) {
        return null;
    }

    public static /* synthetic */ boolean j0(d33 d33Var) {
        return B0(d33Var);
    }

    public static /* synthetic */ boolean k0(d33 d33Var) {
        return C0(d33Var);
    }

    public static /* synthetic */ boolean l0(d33 d33Var) {
        return D0(d33Var);
    }

    public static j62 v0(v40 v40Var) {
        return new i62$d(v40Var);
    }

    @Override // defpackage.c75
    public Set B() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.c75
    public j75$b D(bi0 bi0Var) {
        return i62$b.d(bi0Var);
    }

    public boolean E0() {
        return ((Boolean) l().b(k62.b0, Boolean.FALSE)).booleanValue();
    }

    public final boolean F0() {
        if (i() == null) {
            return false;
        }
        i().h().d0(null);
        return false;
    }

    public void G0() {
        synchronized (this.t) {
            try {
                if (this.t.get() != null) {
                    return;
                }
                this.t.set(Integer.valueOf(u0()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void H0(Executor executor, i62$e i62_e, i62$f i62_f) {
        m62 m62Var = new m62(4, "Not bound to a valid Camera [" + this + "]", null);
        if (i62_e != null) {
            i62_e.d(m62Var);
        } else if (i62_f != null) {
            i62_f.a(m62Var);
        } else {
            xm5.a("Must have either in-memory or on-disk callback.");
        }
    }

    public void I0(Rational rational) {
        this.w = rational;
    }

    public final void J0() {
        K0(this.x);
    }

    public final void K0(i62$i i62_i) {
        j().i(i62_i);
    }

    public yl2 L0(List list) {
        wy4.b();
        return vw1.x(j().e(list, this.s, this.u), new h62(), b70.a());
    }

    public void M0(Executor executor, i62$e i62_e) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            b70.c().execute(new e62(this, executor, i62_e));
        } else {
            N0(executor, i62_e, null, null, null);
        }
    }

    @Override // defpackage.c75
    public void N() {
        hw3.h(i(), "Attached camera cannot be null");
        if (u0() != 3 || s0() == 0) {
            return;
        }
        xm5.a("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
    }

    public final void N0(Executor executor, i62$e i62_e, i62$f i62_f, i62$g i62_g, i62$g i62_g2) {
        wy4.b();
        if (u0() == 3 && this.x.g() == null) {
            xm5.a("ScreenFlash not set for FLASH_MODE_SCREEN");
            return;
        }
        b50 b50VarI = i();
        if (b50VarI == null || !G()) {
            H0(executor, i62_e, i62_f);
            return;
        }
        boolean z = l().U() != 0;
        if (z) {
            xm5.a("Simultaneous capture RAW and JPEG needs two output file options");
            return;
        }
        sv4 sv4Var = this.A;
        Objects.requireNonNull(sv4Var);
        sv4Var.c(cw4.v(executor, i62_e, i62_f, i62_g, i62_g2, z0(), y(), t(b50VarI), w0(), t0(), z, this.y.r()));
    }

    @Override // defpackage.c75
    public void O() {
        wn2.a("ImageCapture", "onCameraControlReady");
        O0();
        J0();
    }

    public final void O0() {
        synchronized (this.t) {
            try {
                if (this.t.get() != null) {
                    return;
                }
                j().h(u0());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c75
    public j75 P(w40 w40Var, j75$b j75_b) {
        m0(j75_b);
        if (w40Var.o().a(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            d33 d33VarA = j75_b.a();
            bi0$a bi0_a = k62.W;
            Boolean bool2 = Boolean.TRUE;
            if (bool.equals(d33VarA.b(bi0_a, bool2))) {
                wn2.l("ImageCapture", "Device quirk suggests software JPEG encoder, but it has been explicitly disabled.");
            } else {
                wn2.e("ImageCapture", "Requesting software JPEG due to device quirk.");
                j75_b.a().I(bi0_a, bool2);
            }
        }
        boolean zR0 = r0(j75_b.a());
        Integer num = (Integer) j75_b.a().b(k62.S, null);
        if (num != null) {
            hw3.b(!F0() || num.intValue() == 256, "Cannot set non-JPEG buffer format with Extensions enabled.");
            j75_b.a().I(w62.j, Integer.valueOf(zR0 ? 35 : num.intValue()));
        } else if (B0(j75_b.a())) {
            j75_b.a().I(w62.j, 32);
        } else if (C0(j75_b.a())) {
            j75_b.a().I(w62.j, 32);
            j75_b.a().I(w62.k, 256);
        } else if (D0(j75_b.a())) {
            j75_b.a().I(w62.j, 4101);
            j75_b.a().I(w62.l, l51.c);
        } else if (zR0) {
            j75_b.a().I(w62.j, 35);
        } else {
            List list = (List) j75_b.a().b(y62.t, null);
            if (list == null || A0(list, 256)) {
                j75_b.a().I(w62.j, 256);
            } else if (A0(list, 35)) {
                j75_b.a().I(w62.j, 35);
            }
        }
        return j75_b.b();
    }

    public void P0() {
        synchronized (this.t) {
            try {
                Integer num = (Integer) this.t.getAndSet(null);
                if (num == null) {
                    return;
                }
                if (num.intValue() != u0()) {
                    O0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.c75
    public void R() {
        i0();
    }

    @Override // defpackage.c75
    public nn4 S(bi0 bi0Var) {
        this.y.g(bi0Var);
        b0(c62.a(this.y.p()));
        return g().i().d(bi0Var).a();
    }

    @Override // defpackage.c75
    public nn4 T(nn4 nn4Var, nn4 nn4Var2) {
        wn2.a("ImageCapture", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + nn4Var + ", secondaryStreamSpec " + nn4Var2);
        mf4$b mf4_bQ0 = q0(k(), (k62) l(), nn4Var);
        this.y = mf4_bQ0;
        b0(c62.a(mf4_bQ0.p()));
        J();
        return nn4Var;
    }

    @Override // defpackage.c75
    public void U() {
        i0();
        o0();
        K0(null);
    }

    public final void i0() {
        this.x.e();
        sv4 sv4Var = this.A;
        if (sv4Var != null) {
            sv4Var.b();
        }
    }

    @Override // defpackage.c75
    public j75 m(boolean z, k75 k75Var) {
        i62$c i62_c = D;
        bi0 bi0VarA = k75Var.a(i62_c.a().S(), t0());
        if (z) {
            bi0VarA = bi0.Q(bi0VarA, i62_c.a());
        }
        if (bi0VarA == null) {
            return null;
        }
        return D(bi0VarA).b();
    }

    public final void m0(j75$b j75_b) {
        Set<wy1> setO = o();
        if (setO != null) {
            int iE = 0;
            for (wy1 wy1Var : setO) {
                if (wy1Var instanceof t62) {
                    iE = ((t62) wy1Var).e();
                }
            }
            j75_b.a().I(k62.T, Integer.valueOf(iE));
        }
    }

    public final zv3 n0(int i, Size size) {
        y0();
        return null;
    }

    public final void o0() {
        p0(false);
    }

    public final void p0(boolean z) {
        sv4 sv4Var;
        wy4.b();
        mf4$c mf4_c = this.B;
        if (mf4_c != null) {
            mf4_c.b();
            this.B = null;
        }
        z62 z62Var = this.z;
        if (z62Var != null) {
            z62Var.a();
            this.z = null;
        }
        if (!z && (sv4Var = this.A) != null) {
            sv4Var.b();
            this.A = null;
        }
        j().c();
    }

    public final mf4$b q0(String str, k62 k62Var, nn4 nn4Var) {
        wy4.b();
        String.format("createPipeline(cameraId: %s, streamSpec: %s)", str, nn4Var);
        Size sizeF = nn4Var.f();
        b50 b50VarI = i();
        Objects.requireNonNull(b50VarI);
        boolean z = !b50VarI.p();
        if (this.z != null) {
            hw3.i(z);
            this.z.a();
        }
        Set setE = v0(i().b()).e();
        hw3.b(setE.contains(Integer.valueOf(x0())), "The specified output format (" + x0() + ") is not supported by current configuration. Supported output formats: " + setE);
        CameraCharacteristics cameraCharacteristics = null;
        zv3 zv3VarN0 = E0() ? n0(k62Var.o(), sizeF) : null;
        if (i() != null) {
            try {
                Object objL = i().l().l();
                if (objL instanceof CameraCharacteristics) {
                    cameraCharacteristics = (CameraCharacteristics) objL;
                }
            } catch (Exception e) {
                Log.e("ImageCapture", "getCameraCharacteristics failed", e);
            }
        }
        CameraCharacteristics cameraCharacteristics2 = cameraCharacteristics;
        n();
        this.z = new z62(k62Var, sizeF, cameraCharacteristics2, null, z, zv3VarN0);
        sv4 sv4VarA = this.A;
        if (sv4VarA == null) {
            sv4VarA = l().p().a(this.C);
            this.A = sv4VarA;
        }
        sv4VarA.d(this.z);
        mf4$b mf4_bF = this.z.f(nn4Var.f());
        mf4_bF.y(nn4Var.g());
        if (t0() == 2 && !nn4Var.h()) {
            j().a(mf4_bF);
        }
        if (nn4Var.d() != null) {
            mf4_bF.g(nn4Var.d());
        }
        mf4$c mf4_c = this.B;
        if (mf4_c != null) {
            mf4_c.b();
        }
        mf4$c mf4_c2 = new mf4$c(new g62(this));
        this.B = mf4_c2;
        mf4_bF.s(mf4_c2);
        return mf4_bF;
    }

    public boolean r0(d33 d33Var) {
        boolean z;
        Boolean bool = Boolean.TRUE;
        bi0$a bi0_a = k62.W;
        Boolean bool2 = Boolean.FALSE;
        boolean z2 = false;
        if (bool.equals(d33Var.b(bi0_a, bool2))) {
            if (F0()) {
                wn2.l("ImageCapture", "Software JPEG cannot be used with Extensions.");
                z = false;
            } else {
                z = true;
            }
            Integer num = (Integer) d33Var.b(k62.S, null);
            if (num == null || num.intValue() == 256) {
                z2 = z;
            } else {
                wn2.l("ImageCapture", "Software JPEG cannot be used with non-JPEG output buffer format.");
            }
            if (!z2) {
                wn2.l("ImageCapture", "Unable to support software JPEG. Disabling.");
                d33Var.I(bi0_a, bool2);
            }
        }
        return z2;
    }

    public final int s0() {
        b50 b50VarI = i();
        if (b50VarI != null) {
            return b50VarI.b().i();
        }
        return -1;
    }

    public int t0() {
        return this.s;
    }

    public String toString() {
        return "ImageCapture:" + r();
    }

    public int u0() {
        int iG0;
        synchronized (this.t) {
            iG0 = this.v;
            if (iG0 == -1) {
                iG0 = ((k62) l()).g0(2);
            }
        }
        return iG0;
    }

    public final int w0() {
        k62 k62Var = (k62) l();
        if (k62Var.e(k62.Y)) {
            return k62Var.k0();
        }
        int i = this.s;
        if (i == 0) {
            return 100;
        }
        if (i == 1 || i == 2) {
            return 95;
        }
        b62.a("CaptureMode ", this.s, " is invalid");
        return 0;
    }

    public int x0() {
        return ((Integer) hw3.g((Integer) l().b(k62.T, 0))).intValue();
    }

    public final of4 y0() {
        i().h().d0(null);
        return null;
    }

    public final Rect z0() {
        Rect rectE = E();
        Size sizeH = h();
        Objects.requireNonNull(sizeH);
        if (rectE != null) {
            return rectE;
        }
        if (!t72.h(this.w)) {
            return new Rect(0, 0, sizeH.getWidth(), sizeH.getHeight());
        }
        b50 b50VarI = i();
        Objects.requireNonNull(b50VarI);
        int iT = t(b50VarI);
        Rational rational = new Rational(this.w.getDenominator(), this.w.getNumerator());
        if (!t25.i(iT)) {
            rational = this.w;
        }
        Rect rectA = t72.a(sizeH, rational);
        Objects.requireNonNull(rectA);
        return rectA;
    }
}
