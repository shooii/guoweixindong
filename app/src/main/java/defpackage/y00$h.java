package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$h implements y00$e {
    public static final long g = 2000000000;
    public final mz a;
    public final int b;
    public boolean c = false;
    public final Executor d;
    public final ScheduledExecutorService e;
    public final boolean f;

    public y00$h(mz mzVar, int i, Executor executor, ScheduledExecutorService scheduledExecutorService, boolean z) {
        this.a = mzVar;
        this.b = i;
        this.d = executor;
        this.e = scheduledExecutorService;
        this.f = z;
    }

    public static /* synthetic */ yl2 d(y00$h y00_h, Void r1) {
        return y00_h.f ? y00_h.a.K().U() : vw1.p(null);
    }

    public static /* synthetic */ Object e(y00$h y00_h, iy$a iy_a) {
        y00_h.a.W().e(iy_a, 2);
        return "TorchOn";
    }

    public static /* synthetic */ boolean f(TotalCaptureResult totalCaptureResult) {
        return y00.d(totalCaptureResult, true);
    }

    public static /* synthetic */ Boolean g(TotalCaptureResult totalCaptureResult) {
        return Boolean.FALSE;
    }

    public static /* synthetic */ yl2 h(y00$h y00_h, Void r4) {
        return y00.i(g, y00_h.e, y00_h.a, new b20());
    }

    @Override // defpackage.y00$e
    public yl2 a(TotalCaptureResult totalCaptureResult) {
        wn2.a("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + y00.e(this.b, totalCaptureResult));
        if (y00.e(this.b, totalCaptureResult)) {
            if (this.a.d0()) {
                wn2.a("Camera2CapturePipeline", "Low-light boost already on, not turn on");
            } else {
                if (!this.a.h0()) {
                    wn2.a("Camera2CapturePipeline", "Turn on torch");
                    this.c = true;
                    return lw1.b(iy.a(new x10(this))).f(new y10(this), this.d).f(new z10(this), this.d).e(new a20(), b70.a());
                }
                wn2.a("Camera2CapturePipeline", "Torch already on, not turn on");
            }
        }
        return vw1.p(Boolean.FALSE);
    }

    @Override // defpackage.y00$e
    public boolean b() {
        return this.b == 0;
    }

    @Override // defpackage.y00$e
    public void c() {
        if (this.c) {
            this.a.W().e(null, 0);
            wn2.a("Camera2CapturePipeline", "Turning off torch");
            if (this.f) {
                this.a.K().q(false, true);
            }
        }
    }
}
