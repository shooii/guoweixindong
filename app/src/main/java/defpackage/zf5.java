package defpackage;

import net.bitdynamic.bitdynamicapp.model.FaceDialogueModel;
import net.bitdynamic.bitdynamicapp.view.WebSocketSpeechActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class zf5 implements Runnable {
    public final /* synthetic */ WebSocketSpeechActivity a;
    public final /* synthetic */ FaceDialogueModel b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ zf5(WebSocketSpeechActivity webSocketSpeechActivity, FaceDialogueModel faceDialogueModel, String str, String str2) {
        this.a = webSocketSpeechActivity;
        this.b = faceDialogueModel;
        this.c = str;
        this.d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WebSocketSpeechActivity.J0(this.a, this.b, this.c, this.d);
    }
}
