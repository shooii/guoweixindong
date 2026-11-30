package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00 {
    public final mz a;
    public final n75 b;
    public final boolean c;
    public final xz3 d;
    public final Executor e;
    public final ScheduledExecutorService f;
    public final boolean g;
    public int h = 1;

    public y00(mz mzVar, r30 r30Var, xz3 xz3Var, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.a = mzVar;
        Integer num = (Integer) r30Var.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        this.g = num != null && num.intValue() == 2;
        this.e = executor;
        this.f = scheduledExecutorService;
        this.d = xz3Var;
        this.b = new n75(xz3Var);
        this.c = oq1.a(new r00(r30Var));
    }

    public static /* synthetic */ void a(mz mzVar, y00$f y00_f) {
        mzVar.i0(y00_f);
    }

    public static boolean d(TotalCaptureResult totalCaptureResult, boolean z) {
        if (totalCaptureResult == null) {
            return false;
        }
        return uk0.a(new oy(totalCaptureResult), z);
    }

    public static boolean e(int i, TotalCaptureResult totalCaptureResult) {
        wn2.a("Camera2CapturePipeline", "isFlashRequired: flashMode = " + i);
        if (i == 0) {
            Integer num = totalCaptureResult != null ? (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AE_STATE) : null;
            wn2.a("Camera2CapturePipeline", "isFlashRequired: aeState = " + num);
            return num != null && num.intValue() == 4;
        }
        if (i != 1) {
            if (i == 2) {
                return false;
            }
            if (i != 3) {
                throw new AssertionError(i);
            }
        }
        return true;
    }

    public static yl2 i(long j, ScheduledExecutorService scheduledExecutorService, mz mzVar, y00$f$a y00_f_a) {
        return vw1.r(j / 1000000, scheduledExecutorService, null, true, j(mzVar, y00_f_a));
    }

    public static yl2 j(mz mzVar, y00$f$a y00_f_a) {
        y00$f y00_f = new y00$f(y00_f_a);
        mzVar.B(y00_f);
        yl2 yl2VarC = y00_f.c();
        yl2VarC.a(new v00(mzVar, y00_f), mzVar.c);
        return yl2VarC;
    }

    public y00$d b(int i, int i2, int i3) {
        int i4;
        po3 po3Var = new po3(this.d);
        y00$d y00_d = new y00$d(this.h, this.e, this.f, this.a, this.g, po3Var);
        if (i == 0) {
            y00_d.f(new y00$b(this.a));
        }
        if (i2 != 3) {
            if (this.c) {
                if (f(i3)) {
                    i4 = i2;
                    y00_d.f(new y00$h(this.a, i4, this.e, this.f, (this.b.a() || this.a.c0()) ? false : true));
                } else {
                    i4 = i2;
                    y00_d.f(new y00$a(this.a, i4, po3Var));
                }
            }
            wn2.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i + ", flashMode = " + i4 + ", flashType = " + i3 + ", pipeline tasks = " + y00_d.h);
            return y00_d;
        }
        y00_d.f(new y00$g(this.a, this.e, this.f, new m75(this.d)));
        i4 = i2;
        wn2.a("Camera2CapturePipeline", "createPipeline: captureMode = " + i + ", flashMode = " + i4 + ", flashType = " + i3 + ", pipeline tasks = " + y00_d.h);
        return y00_d;
    }

    public e30 c(int i, int i2, int i3) {
        return new y00$c(b(i, i2, i3), this.e, i2);
    }

    public final boolean f(int i) {
        return this.b.a() || this.h == 3 || i == 1;
    }

    public void g(int i) {
        this.h = i;
    }

    public yl2 h(List list, int i, int i2, int i3) {
        return vw1.s(b(i, i2, i3).i(list, i2));
    }
}
