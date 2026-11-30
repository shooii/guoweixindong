package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$a implements y00$e {
    public final mz a;
    public final po3 b;
    public final int c;
    public boolean d = false;

    public y00$a(mz mzVar, int i, po3 po3Var) {
        this.a = mzVar;
        this.c = i;
        this.b = po3Var;
    }

    public static /* synthetic */ Boolean d(Void r0) {
        return Boolean.TRUE;
    }

    public static /* synthetic */ Object e(y00$a y00_a, iy$a iy_a) {
        y00_a.a.K().V(iy_a);
        y00_a.b.b();
        return "AePreCapture";
    }

    @Override // defpackage.y00$e
    public yl2 a(TotalCaptureResult totalCaptureResult) {
        if (this.a.d0() || !y00.e(this.c, totalCaptureResult)) {
            return vw1.p(Boolean.FALSE);
        }
        wn2.a("Camera2CapturePipeline", "Trigger AE");
        this.d = true;
        return lw1.b(iy.a(new w00(this))).e(new x00(), b70.a());
    }

    @Override // defpackage.y00$e
    public boolean b() {
        return this.c == 0;
    }

    @Override // defpackage.y00$e
    public void c() {
        if (this.d) {
            wn2.a("Camera2CapturePipeline", "cancel TriggerAePreCapture");
            this.a.K().q(false, true);
            this.b.a();
        }
    }
}
