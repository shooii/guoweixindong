package defpackage;

import net.bitdynamic.bitdynamicapp.view.FaceToFaceActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class og1 implements Runnable {
    public final /* synthetic */ FaceToFaceActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ og1(FaceToFaceActivity faceToFaceActivity, int i) {
        this.a = faceToFaceActivity;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceToFaceActivity.R0(this.a, this.b);
    }
}
