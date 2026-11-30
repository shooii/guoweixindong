package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class e10 implements se {
    public final /* synthetic */ y00$d a;
    public final /* synthetic */ int b;

    public /* synthetic */ e10(y00$d y00_d, int i) {
        this.a = y00_d;
        this.b = i;
    }

    @Override // defpackage.se
    public final yl2 apply(Object obj) {
        return y00$d.a(this.a, this.b, (TotalCaptureResult) obj);
    }
}
