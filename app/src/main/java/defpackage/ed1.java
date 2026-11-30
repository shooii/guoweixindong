package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.util.Range;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ed1 {
    public final mz a;
    public final gd1 b;
    public final Executor c;
    public boolean d = false;
    public iy$a e;
    public mz$c f;

    public ed1(mz mzVar, r30 r30Var, Executor executor) {
        this.a = mzVar;
        this.b = new gd1(r30Var, 0);
        this.c = executor;
    }

    public static /* synthetic */ void a(ed1 ed1Var, iy$a iy_a, int i) {
        if (!ed1Var.d) {
            ed1Var.b.e(0);
            iy_a.f(new z30$a("Camera is not active."));
            return;
        }
        ed1Var.d();
        hw3.j(ed1Var.e == null, "mRunningCompleter should be null when starting set a new exposure compensation value");
        hw3.j(ed1Var.f == null, "mRunningCaptureResultListener should be null when starting set a new exposure compensation value");
        dd1 dd1Var = new dd1(i, iy_a);
        ed1Var.f = dd1Var;
        ed1Var.e = iy_a;
        ed1Var.a.B(dd1Var);
        ed1Var.a.u0();
    }

    public static /* synthetic */ Object b(ed1 ed1Var, int i, iy$a iy_a) {
        ed1Var.c.execute(new cd1(ed1Var, iy_a, i));
        return "setExposureCompensationIndex[" + i + "]";
    }

    public static /* synthetic */ boolean c(int i, iy$a iy_a, TotalCaptureResult totalCaptureResult) {
        Integer num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE);
        Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_EXPOSURE_COMPENSATION);
        if (num == null || num2 == null) {
            if (num2 == null || num2.intValue() != i) {
                return false;
            }
            iy_a.c(Integer.valueOf(i));
            return true;
        }
        int iIntValue = num.intValue();
        if ((iIntValue != 2 && iIntValue != 3 && iIntValue != 4) || num2.intValue() != i) {
            return false;
        }
        iy_a.c(Integer.valueOf(i));
        return true;
    }

    public static fd1 e(r30 r30Var) {
        return new gd1(r30Var, 0);
    }

    public final void d() {
        iy$a iy_a = this.e;
        if (iy_a != null) {
            iy_a.f(new z30$a("Cancelled by another setExposureCompensationIndex()"));
            this.e = null;
        }
        mz$c mz_c = this.f;
        if (mz_c != null) {
            this.a.i0(mz_c);
            this.f = null;
        }
    }

    public fd1 f() {
        return this.b;
    }

    public void g(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
        if (z) {
            return;
        }
        this.b.e(0);
        d();
    }

    public void h(k20$a k20_a) {
        k20_a.g(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION, Integer.valueOf(this.b.d()), bi0$c.REQUIRED);
    }

    public yl2 i(int i) {
        if (!this.b.b()) {
            return vw1.n(new IllegalArgumentException("ExposureCompensation is not supported"));
        }
        Range rangeC = this.b.c();
        if (rangeC.contains(Integer.valueOf(i))) {
            this.b.e(i);
            return vw1.s(iy.a(new bd1(this, i)));
        }
        return vw1.n(new IllegalArgumentException("Requested ExposureCompensation " + i + " is not within valid range [" + rangeC.getUpper() + ".." + rangeC.getLower() + "]"));
    }
}
