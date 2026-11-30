package defpackage;

import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class sx implements Runnable {
    public final /* synthetic */ CallTranslateActivity a;
    public final /* synthetic */ FaceDialogueModel b;

    public /* synthetic */ sx(CallTranslateActivity callTranslateActivity, FaceDialogueModel faceDialogueModel) {
        this.a = callTranslateActivity;
        this.b = faceDialogueModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CallTranslateActivity.R0(this.a, this.b);
    }
}
