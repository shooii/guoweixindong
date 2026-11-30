package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFace2Activity$a implements Runnable {
    public final /* synthetic */ FaceToFace2Activity a;

    public FaceToFace2Activity$a(FaceToFace2Activity faceToFace2Activity) {
        this.a = faceToFace2Activity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            FaceToFace2Activity.B1(this.a).setUsedTranslateDuration(FaceToFace2Activity.E1(this.a) - FaceToFace2Activity.v1(this.a));
            int iA1 = FaceToFace2Activity.A1(this.a);
            FaceToFace2Activity faceToFace2Activity = this.a;
            if (iA1 == 2) {
                zo3.p(FaceToFace2Activity.B1(faceToFace2Activity));
            } else {
                zo3.q(FaceToFace2Activity.B1(faceToFace2Activity));
            }
            this.a.u0.postDelayed(this, 5000L);
        } catch (Exception e) {
            e.printStackTrace();
            this.a.u0.postDelayed(this, 5000L);
        }
    }
}
