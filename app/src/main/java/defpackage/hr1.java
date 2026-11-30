package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class hr1 implements mz$c {
    public final /* synthetic */ nr1 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ iy$a c;

    public /* synthetic */ hr1(nr1 nr1Var, long j, iy$a iy_a) {
        this.a = nr1Var;
        this.b = j;
        this.c = iy_a;
    }

    @Override // defpackage.mz$c
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return nr1.i(this.a, this.b, this.c, totalCaptureResult);
    }
}
