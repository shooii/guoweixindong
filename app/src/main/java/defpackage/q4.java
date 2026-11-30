package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import net.bitdynamic.bitdynamicapp.view.AiDynamicMainActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class q4 implements Runnable {
    public final /* synthetic */ AiDynamicMainActivity a;
    public final /* synthetic */ AiChatModel b;

    public /* synthetic */ q4(AiDynamicMainActivity aiDynamicMainActivity, AiChatModel aiChatModel) {
        this.a = aiDynamicMainActivity;
        this.b = aiChatModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiDynamicMainActivity.g1(this.a, this.b);
    }
}
