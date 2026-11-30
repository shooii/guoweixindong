package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class mr1 implements mz$c {
    public final /* synthetic */ nr1 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;

    public /* synthetic */ mr1(nr1 nr1Var, int i, long j) {
        this.a = nr1Var;
        this.b = i;
        this.c = j;
    }

    @Override // defpackage.mz$c
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return nr1.a(this.a, this.b, this.c, totalCaptureResult);
    }
}
