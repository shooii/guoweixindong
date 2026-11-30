package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$f implements mz$c {
    public iy$a a;
    public final yl2 b = iy.a(new i10(this));
    public final y00$f$a c;

    public y00$f(y00$f$a y00_f_a) {
        this.c = y00_f_a;
    }

    public static /* synthetic */ Object b(y00$f y00_f, iy$a iy_a) {
        y00_f.a = iy_a;
        return "waitFor3AResult";
    }

    @Override // defpackage.mz$c
    public boolean a(TotalCaptureResult totalCaptureResult) {
        y00$f$a y00_f_a = this.c;
        if (y00_f_a != null && !y00_f_a.a(totalCaptureResult)) {
            return false;
        }
        this.a.c(totalCaptureResult);
        return true;
    }

    public yl2 c() {
        return this.b;
    }
}
