package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import net.bitdynamic.bitdynamicapp.view.AiVoiceChatActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class e8 implements Runnable {
    public final /* synthetic */ AiVoiceChatActivity a;
    public final /* synthetic */ AiChatModel b;

    public /* synthetic */ e8(AiVoiceChatActivity aiVoiceChatActivity, AiChatModel aiChatModel) {
        this.a = aiVoiceChatActivity;
        this.b = aiChatModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiVoiceChatActivity.U0(this.a, this.b);
    }
}
