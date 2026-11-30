package defpackage;

import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dk3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ FaceDialogueModel e;

    public /* synthetic */ dk3(OfflineTranslationActivity offlineTranslationActivity, int i, int i2, String str, FaceDialogueModel faceDialogueModel) {
        this.a = offlineTranslationActivity;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = faceDialogueModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.c1(this.a, this.b, this.c, this.d, this.e);
    }
}
