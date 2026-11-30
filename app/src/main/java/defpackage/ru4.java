package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraConstrainedHighSpeedCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.view.Surface;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ru4 extends lu4$c implements lu4, lu4$a {
    public final t80 b;
    public final Handler c;
    public final Executor d;
    public final ScheduledExecutorService e;
    public lu4$c f;
    public i30 g;
    public yl2 h;
    public iy$a i;
    public yl2 j;
    public final Object a = new Object();
    public List k = null;
    public boolean l = false;
    public boolean m = false;
    public boolean n = false;

    public ru4(t80 t80Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        this.b = t80Var;
        this.c = handler;
        this.d = executor;
        this.e = scheduledExecutorService;
    }

    public static /* synthetic */ void A(ru4 ru4Var, lu4 lu4Var) {
        Objects.requireNonNull(ru4Var.f);
        ru4Var.f.w(lu4Var);
    }

    public static /* synthetic */ yl2 B(ru4 ru4Var, List list, List list2) {
        ru4Var.getClass();
        wn2.a("SyncCaptureSessionBase", "[" + ru4Var + "] getSurface done with results: " + list2);
        if (list2.isEmpty()) {
            return vw1.n(new IllegalArgumentException("Unable to open capture session without surfaces"));
        }
        return list2.contains(null) ? vw1.n(new zw0$a("Surface closed", (zw0) list.get(list2.indexOf(null)))) : vw1.p(list2);
    }

    public static /* synthetic */ void C(ru4 ru4Var) {
        ru4Var.w(ru4Var);
    }

    public static /* synthetic */ void y(ru4 ru4Var, lu4 lu4Var) {
        ru4Var.b.g(ru4Var);
        ru4Var.w(lu4Var);
        if (ru4Var.g != null) {
            Objects.requireNonNull(ru4Var.f);
            ru4Var.f.s(lu4Var);
        } else {
            wn2.l("SyncCaptureSessionBase", "[" + ru4Var + "] Cannot call onClosed() when the CameraCaptureSession is not correctly configured.");
        }
    }

    public static /* synthetic */ Object z(ru4 ru4Var, List list, d40 d40Var, nf4 nf4Var, iy$a iy_a) {
        String str;
        synchronized (ru4Var.a) {
            ru4Var.E(list);
            hw3.j(ru4Var.i == null, "The openCaptureSessionCompleter can only set once!");
            ru4Var.i = iy_a;
            d40Var.a(nf4Var);
            str = "openCaptureSession[session=" + ru4Var + "]";
        }
        return str;
    }

    public void D(CameraCaptureSession cameraCaptureSession) {
        if (this.g == null) {
            this.g = i30.e(cameraCaptureSession, this.c);
        }
    }

    public void E(List list) {
        synchronized (this.a) {
            G();
            cx0.d(list);
            this.k = list;
        }
    }

    public boolean F() {
        boolean z;
        synchronized (this.a) {
            z = this.h != null;
        }
        return z;
    }

    public void G() {
        synchronized (this.a) {
            try {
                List list = this.k;
                if (list != null) {
                    cx0.c(list);
                    this.k = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4
    public void a() {
        G();
    }

    @Override // defpackage.lu4$a
    public nf4 b(int i, List list, lu4$c lu4_c) {
        this.f = lu4_c;
        return new nf4(i, list, l(), new ru4$b(this));
    }

    @Override // defpackage.lu4
    public void close() {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        this.b.h(this);
        this.g.d().close();
        l().execute(new pu4(this));
    }

    @Override // defpackage.lu4
    public void d() throws CameraAccessException {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        this.g.d().abortCaptures();
    }

    @Override // defpackage.lu4
    public CameraDevice e() {
        hw3.g(this.g);
        return this.g.d().getDevice();
    }

    @Override // defpackage.lu4
    public int f(CaptureRequest captureRequest, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        return this.g.c(captureRequest, l(), cameraCaptureSession$CaptureCallback);
    }

    @Override // defpackage.lu4
    public List g(CaptureRequest captureRequest) {
        CameraCaptureSession cameraCaptureSessionD = ((i30) hw3.g(this.g)).d();
        return cameraCaptureSessionD instanceof CameraConstrainedHighSpeedCaptureSession ? ru4$c.a((CameraConstrainedHighSpeedCaptureSession) cameraCaptureSessionD, captureRequest) : Collections.EMPTY_LIST;
    }

    @Override // defpackage.lu4$a
    public yl2 h(List list, long j) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return vw1.n(new CancellationException("Opener is disabled"));
                }
                lw1 lw1VarF = lw1.b(cx0.e(list, false, j, l(), this.e)).f(new nu4(this, list), l());
                this.j = lw1VarF;
                return vw1.s(lw1VarF);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4
    public int i(List list, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        return this.g.b(list, l(), cameraCaptureSession$CaptureCallback);
    }

    @Override // defpackage.lu4
    public int j(List list, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        return this.g.a(list, l(), cameraCaptureSession$CaptureCallback);
    }

    @Override // defpackage.lu4
    public i30 k() {
        hw3.g(this.g);
        return this.g;
    }

    @Override // defpackage.lu4$a
    public Executor l() {
        return this.d;
    }

    @Override // defpackage.lu4$a
    public yl2 m(CameraDevice cameraDevice, nf4 nf4Var, List list) {
        synchronized (this.a) {
            try {
                if (this.m) {
                    return vw1.n(new CancellationException("Opener is disabled"));
                }
                this.b.k(this);
                yl2 yl2VarA = iy.a(new qu4(this, list, d40.b(cameraDevice, this.c), nf4Var));
                this.h = yl2VarA;
                vw1.j(yl2VarA, new ru4$a(this), b70.a());
                return vw1.s(this.h);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu4
    public void o() throws CameraAccessException {
        hw3.h(this.g, "Need to call openCaptureSession before using this API.");
        this.g.d().stopRepeating();
    }

    @Override // defpackage.lu4$c
    public void q(lu4 lu4Var) {
        Objects.requireNonNull(this.f);
        this.f.q(lu4Var);
    }

    @Override // defpackage.lu4$c
    public void r(lu4 lu4Var) {
        Objects.requireNonNull(this.f);
        this.f.r(lu4Var);
    }

    @Override // defpackage.lu4$c
    public void s(lu4 lu4Var) {
        yl2 yl2Var;
        synchronized (this.a) {
            try {
                if (this.l) {
                    yl2Var = null;
                } else {
                    this.l = true;
                    hw3.h(this.h, "Need to call openCaptureSession before using this API.");
                    yl2Var = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        a();
        if (yl2Var != null) {
            yl2Var.a(new mu4(this, lu4Var), b70.a());
        }
    }

    @Override // defpackage.lu4$a
    public boolean stop() {
        boolean z;
        Future future = null;
        try {
            synchronized (this.a) {
                try {
                    if (!this.m) {
                        Future future2 = this.j;
                        future = future2 != null ? future2 : null;
                        this.m = true;
                    }
                    z = !F();
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (future != null) {
                future.cancel(true);
            }
            return z;
        } catch (Throwable th2) {
            if (future != null) {
                future.cancel(true);
            }
            throw th2;
        }
    }

    @Override // defpackage.lu4$c
    public void t(lu4 lu4Var) {
        Objects.requireNonNull(this.f);
        a();
        this.b.i(this);
        this.f.t(lu4Var);
    }

    @Override // defpackage.lu4$c
    public void u(lu4 lu4Var) {
        Objects.requireNonNull(this.f);
        this.b.j(this);
        this.f.u(lu4Var);
    }

    @Override // defpackage.lu4$c
    public void v(lu4 lu4Var) {
        Objects.requireNonNull(this.f);
        this.f.v(lu4Var);
    }

    @Override // defpackage.lu4$c
    public void w(lu4 lu4Var) {
        yl2 yl2Var;
        synchronized (this.a) {
            try {
                if (this.n) {
                    yl2Var = null;
                } else {
                    this.n = true;
                    hw3.h(this.h, "Need to call openCaptureSession before using this API.");
                    yl2Var = this.h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (yl2Var != null) {
            yl2Var.a(new ou4(this, lu4Var), b70.a());
        }
    }

    @Override // defpackage.lu4$c
    public void x(lu4 lu4Var, Surface surface) {
        Objects.requireNonNull(this.f);
        this.f.x(lu4Var, surface);
    }

    @Override // defpackage.lu4
    public lu4$c n() {
        return this;
    }

    @Override // defpackage.lu4
    public void c(int i) {
    }
}
