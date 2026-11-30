package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$g implements y00$e {
    public static final long f = 2000000000;
    public final mz a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final i62$i d;
    public final m75 e;

    public y00$g(mz mzVar, Executor executor, ScheduledExecutorService scheduledExecutorService, m75 m75Var) {
        this.a = mzVar;
        this.b = executor;
        this.c = scheduledExecutorService;
        this.e = m75Var;
        i62$i i62_iP = mzVar.P();
        Objects.requireNonNull(i62_iP);
        this.d = i62_iP;
    }

    public static /* synthetic */ void d(y00$g y00_g, AtomicReference atomicReference, iy$a iy_a) {
        y00_g.getClass();
        wn2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: invoking applyScreenFlashUi");
        y00_g.d.a(System.currentTimeMillis() + 3000, (i62$j) atomicReference.get());
        iy_a.c(null);
    }

    public static /* synthetic */ Boolean e(TotalCaptureResult totalCaptureResult) {
        return Boolean.FALSE;
    }

    public static /* synthetic */ yl2 f(y00$g y00_g, Void r4) {
        return y00.i(f, y00_g.c, y00_g.a, new m10());
    }

    public static /* synthetic */ yl2 g(y00$g y00_g, Void r1) {
        return y00_g.a.K().U();
    }

    public static /* synthetic */ yl2 h(y00$g y00_g, Void r1) {
        y00_g.getClass();
        return iy.a(new k10(y00_g));
    }

    public static /* synthetic */ Object j(y00$g y00_g, AtomicReference atomicReference, iy$a iy_a) {
        y00_g.getClass();
        b70.c().execute(new l10(y00_g, atomicReference, iy_a));
        return "OnScreenFlashStart";
    }

    public static /* synthetic */ void k(iy$a iy_a) {
        wn2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: UI change applied");
        iy_a.c(null);
    }

    public static /* synthetic */ Object l(y00$g y00_g, iy$a iy_a) {
        if (!y00_g.e.a()) {
            iy_a.c(null);
            return "EnableTorchInternal";
        }
        wn2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
        y00_g.a.F(2);
        iy_a.c(null);
        return "EnableTorchInternal";
    }

    public static /* synthetic */ boolean m(TotalCaptureResult totalCaptureResult) {
        return y00.d(totalCaptureResult, false);
    }

    public static /* synthetic */ Object n(AtomicReference atomicReference, iy$a iy_a) {
        atomicReference.set(new n10(iy_a));
        return "OnScreenFlashUiApplied";
    }

    public static /* synthetic */ yl2 o(y00$g y00_g, Void r1) {
        return y00_g.a.K().y(true);
    }

    public static /* synthetic */ yl2 p(y00$g y00_g, yl2 yl2Var, Object obj) {
        return vw1.r(3000L, y00_g.c, null, true, yl2Var);
    }

    @Override // defpackage.y00$e
    public yl2 a(TotalCaptureResult totalCaptureResult) {
        wn2.a("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
        AtomicReference atomicReference = new AtomicReference();
        return lw1.b(iy.a(new q10(this, atomicReference))).f(new r10(this), this.b).f(new s10(this), this.b).f(new t10(this, iy.a(new p10(atomicReference))), this.b).f(new u10(this), this.b).f(new v10(this), this.b).e(new w10(), b70.a());
    }

    @Override // defpackage.y00$e
    public boolean b() {
        return false;
    }

    @Override // defpackage.y00$e
    public void c() {
        wn2.a("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
        if (this.e.a()) {
            this.a.F(0);
        }
        this.a.K().y(false).a(new j10(), this.b);
        this.a.K().q(false, true);
        ScheduledExecutorService scheduledExecutorServiceC = b70.c();
        i62$i i62_i = this.d;
        Objects.requireNonNull(i62_i);
        scheduledExecutorServiceC.execute(new o10(i62_i));
    }

    public static /* synthetic */ void i() {
    }
}
