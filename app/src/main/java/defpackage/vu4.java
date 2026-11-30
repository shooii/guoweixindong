package defpackage;

import android.hardware.camera2.CameraCaptureSession$CaptureCallback;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import androidx.camera.camera2.internal.compat.quirk.CaptureSessionStuckQuirk;
import androidx.camera.camera2.internal.compat.quirk.IncorrectCaptureStateQuirk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vu4 extends ru4 {
    public final ScheduledExecutorService o;
    public final Object p;
    public List q;
    public yl2 r;
    public final xr1 s;
    public final wr1 t;
    public final e64 u;
    public final qf4 v;
    public final AtomicBoolean w;

    public vu4(xz3 xz3Var, xz3 xz3Var2, t80 t80Var, Executor executor, ScheduledExecutorService scheduledExecutorService, Handler handler) {
        super(t80Var, executor, scheduledExecutorService, handler);
        this.p = new Object();
        this.w = new AtomicBoolean(false);
        this.s = new xr1(xz3Var, xz3Var2);
        this.u = new e64(xz3Var.a(CaptureSessionStuckQuirk.class) || xz3Var.a(IncorrectCaptureStateQuirk.class));
        this.t = new wr1(xz3Var2);
        this.v = new qf4(xz3Var2);
        this.o = scheduledExecutorService;
    }

    public static /* synthetic */ void H(vu4 vu4Var, lu4 lu4Var) {
        super.u(lu4Var);
    }

    public static /* synthetic */ yl2 I(vu4 vu4Var, CameraDevice cameraDevice, nf4 nf4Var, List list, List list2) {
        if (vu4Var.v.a()) {
            vu4Var.K();
        }
        vu4Var.L("start openCaptureSession");
        return super.m(cameraDevice, nf4Var, list);
    }

    public static /* synthetic */ void J(vu4 vu4Var) {
        vu4Var.L("Session call super.close()");
        super.close();
    }

    public final void K() {
        Iterator it = this.b.d().iterator();
        while (it.hasNext()) {
            ((lu4) it.next()).close();
        }
    }

    public void L(String str) {
        wn2.a("SyncCaptureSessionImpl", "[" + this + "] " + str);
    }

    @Override // defpackage.ru4, defpackage.lu4
    public void a() {
        super.a();
        this.u.g();
    }

    @Override // defpackage.ru4, defpackage.lu4
    public void c(int i) {
        super.c(i);
        if (i == 5) {
            synchronized (this.p) {
                try {
                    if (F() && this.q != null) {
                        L("Close DeferrableSurfaces for CameraDevice error.");
                        Iterator it = this.q.iterator();
                        while (it.hasNext()) {
                            ((zw0) it.next()).d();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.ru4, defpackage.lu4
    public void close() {
        if (!this.w.compareAndSet(false, true)) {
            L("close() has been called. Skip this invocation.");
            return;
        }
        if (this.v.a()) {
            try {
                L("Call abortCaptures() before closing session.");
                d();
            } catch (Exception e) {
                L("Exception when calling abortCaptures()" + e);
            }
        }
        L("Session call close()");
        this.u.e().a(new tu4(this), l());
    }

    @Override // defpackage.ru4, defpackage.lu4
    public int f(CaptureRequest captureRequest, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return super.f(captureRequest, this.u.d(cameraCaptureSession$CaptureCallback));
    }

    @Override // defpackage.ru4, defpackage.lu4$a
    public yl2 h(List list, long j) {
        yl2 yl2VarH;
        synchronized (this.p) {
            this.q = list;
            yl2VarH = super.h(list, j);
        }
        return yl2VarH;
    }

    @Override // defpackage.ru4, defpackage.lu4
    public int j(List list, CameraCaptureSession$CaptureCallback cameraCaptureSession$CaptureCallback) {
        return super.j(list, this.u.d(cameraCaptureSession$CaptureCallback));
    }

    @Override // defpackage.ru4, defpackage.lu4$a
    public yl2 m(CameraDevice cameraDevice, nf4 nf4Var, List list) {
        yl2 yl2VarS;
        synchronized (this.p) {
            try {
                List listD = this.b.d();
                ArrayList arrayList = new ArrayList();
                Iterator it = listD.iterator();
                while (it.hasNext()) {
                    arrayList.add(((lu4) it.next()).p());
                }
                yl2 yl2VarW = vw1.w(arrayList);
                this.r = yl2VarW;
                yl2VarS = vw1.s(lw1.b(yl2VarW).f(new uu4(this, cameraDevice, nf4Var, list), l()));
            } catch (Throwable th) {
                throw th;
            }
        }
        return yl2VarS;
    }

    @Override // defpackage.lu4
    public yl2 p() {
        return vw1.q(1500L, this.o, this.u.e());
    }

    @Override // defpackage.ru4, defpackage.lu4$c
    public void s(lu4 lu4Var) {
        synchronized (this.p) {
            this.s.a(this.q);
        }
        L("onClosed()");
        super.s(lu4Var);
    }

    @Override // defpackage.ru4, defpackage.lu4$a
    public boolean stop() {
        boolean zStop;
        synchronized (this.p) {
            try {
                if (F()) {
                    this.s.a(this.q);
                } else {
                    yl2 yl2Var = this.r;
                    if (yl2Var != null) {
                        yl2Var.cancel(true);
                    }
                }
                zStop = super.stop();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zStop;
    }

    @Override // defpackage.ru4, defpackage.lu4$c
    public void u(lu4 lu4Var) {
        L("Session onConfigured()");
        this.t.c(lu4Var, this.b.e(), this.b.d(), new su4(this));
    }
}
