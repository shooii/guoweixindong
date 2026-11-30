package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFaceActivity$a implements Runnable {
    public final /* synthetic */ FaceToFaceActivity a;

    public FaceToFaceActivity$a(FaceToFaceActivity faceToFaceActivity) {
        this.a = faceToFaceActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (FaceToFaceActivity.C1(this.a) != null) {
                FaceToFaceActivity.C1(this.a).setUsedTranslateDuration(FaceToFaceActivity.G1(this.a) - FaceToFaceActivity.z1(this.a));
                int iB1 = FaceToFaceActivity.B1(this.a);
                FaceToFaceActivity faceToFaceActivity = this.a;
                if (iB1 == 2) {
                    zo3.p(FaceToFaceActivity.C1(faceToFaceActivity));
                } else {
                    zo3.q(FaceToFaceActivity.C1(faceToFaceActivity));
                }
                FaceToFaceActivity.A1(this.a).postDelayed(this, 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
            FaceToFaceActivity.A1(this.a).postDelayed(this, 5000L);
        }
    }
}
