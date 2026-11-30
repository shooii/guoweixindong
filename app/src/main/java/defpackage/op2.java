package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build$VERSION;
import androidx.lifecycle.l;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class op2 {
    public final mz a;
    public final f33 b;
    public final boolean d;
    public final Executor g;
    public boolean h;
    public iy$a i;
    public boolean j;
    public final mz$c k;
    public final AtomicInteger c = new AtomicInteger(-1);
    public final Object e = new Object();
    public boolean f = false;

    public op2(mz mzVar, r30 r30Var, Executor executor) {
        this.a = mzVar;
        this.g = executor;
        boolean zB = b(r30Var);
        this.d = zB;
        this.b = new f33(-1);
        np2 np2Var = new np2(this);
        this.k = np2Var;
        if (zB) {
            mzVar.B(np2Var);
        }
    }

    public static /* synthetic */ boolean a(op2 op2Var, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (op2Var.i != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.CONTROL_AE_MODE);
            if (num2 != null) {
                if ((num2.intValue() == 6) == op2Var.j) {
                    op2Var.i.c(null);
                    op2Var.i = null;
                    if (Build$VERSION.SDK_INT >= 35) {
                        op2Var.e(op2Var.b, num.intValue());
                    }
                }
            }
        } else if (Build$VERSION.SDK_INT >= 35 && op2Var.j && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_LOW_LIGHT_BOOST_STATE)) != null) {
            op2Var.e(op2Var.b, num.intValue());
        }
        return false;
    }

    public static boolean b(r30 r30Var) {
        int[] iArr;
        if (Build$VERSION.SDK_INT > 34 && (iArr = (int[]) r30Var.a(CameraCharacteristics.CONTROL_AE_AVAILABLE_MODES)) != null) {
            for (int i : iArr) {
                if (i == 6) {
                    return true;
                }
            }
        }
        return false;
    }

    public l c() {
        return this.b;
    }

    public void d(boolean z) {
        if (this.h == z) {
            return;
        }
        this.h = z;
        if (z) {
            return;
        }
        if (this.j) {
            this.j = false;
            this.a.E(false);
            e(this.b, -1);
        }
        iy$a iy_a = this.i;
        if (iy_a != null) {
            iy_a.f(new z30$a("Camera is not active."));
            this.i = null;
        }
    }

    public final void e(f33 f33Var, int i) {
        if (this.c.getAndSet(i) != i) {
            if (wy4.d()) {
                f33Var.n(Integer.valueOf(i));
            } else {
                f33Var.l(Integer.valueOf(i));
            }
        }
    }

    public void f(boolean z) {
        synchronized (this.e) {
            try {
                this.f = z;
                if (z) {
                    if (this.j) {
                        this.j = false;
                        this.a.E(false);
                        e(this.b, -1);
                        iy$a iy_a = this.i;
                        if (iy_a != null) {
                            iy_a.f(new IllegalStateException("Low-light boost is disabled when expected frame rate range exceeds 30 or HDR 10-bit is on."));
                            this.i = null;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
