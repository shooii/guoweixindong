package defpackage;

import java.util.List;
import net.bitdynamic.bitdynamicapp.view.FaceToFaceActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ig1 implements Runnable {
    public final /* synthetic */ FaceToFaceActivity a;
    public final /* synthetic */ List b;

    public /* synthetic */ ig1(FaceToFaceActivity faceToFaceActivity, List list) {
        this.a = faceToFaceActivity;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceToFaceActivity.T0(this.a, this.b);
    }
}
