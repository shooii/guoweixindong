package defpackage;

import net.bitdynamic.bitdynamicapp.view.FaceToFace2Activity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class se1 implements Runnable {
    public final /* synthetic */ FaceToFace2Activity a;
    public final /* synthetic */ float b;

    public /* synthetic */ se1(FaceToFace2Activity faceToFace2Activity, float f) {
        this.a = faceToFace2Activity;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceToFace2Activity.Q0(this.a, this.b);
    }
}
