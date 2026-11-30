package defpackage;

import net.bitdynamic.bitdynamicapp.view.FaceToFaceActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class tg1 implements Runnable {
    public final /* synthetic */ FaceToFaceActivity a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ cj2 e;

    public /* synthetic */ tg1(FaceToFaceActivity faceToFaceActivity, boolean z, String str, String str2, cj2 cj2Var) {
        this.a = faceToFaceActivity;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = cj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FaceToFaceActivity.Q0(this.a, this.b, this.c, this.d, this.e);
    }
}
