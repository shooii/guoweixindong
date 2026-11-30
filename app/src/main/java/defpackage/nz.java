package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class nz implements Runnable {
    public final /* synthetic */ mz$b a;
    public final /* synthetic */ TotalCaptureResult b;

    public /* synthetic */ nz(mz$b mz_b, TotalCaptureResult totalCaptureResult) {
        this.a = mz_b;
        this.b = totalCaptureResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mz$b.a(this.a, this.b);
    }
}
