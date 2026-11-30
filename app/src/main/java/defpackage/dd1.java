package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class dd1 implements mz$c {
    public final /* synthetic */ int a;
    public final /* synthetic */ iy$a b;

    public /* synthetic */ dd1(int i, iy$a iy_a) {
        this.a = i;
        this.b = iy_a;
    }

    @Override // defpackage.mz$c
    public final boolean a(TotalCaptureResult totalCaptureResult) {
        return ed1.c(this.a, this.b, totalCaptureResult);
    }
}
