package defpackage;

import net.bitdynamic.bitdynamicapp.model.AiChatModel;
import net.bitdynamic.bitdynamicapp.view.AiVoiceChatActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class r8 implements Runnable {
    public final /* synthetic */ AiVoiceChatActivity$b a;
    public final /* synthetic */ StringBuilder b;
    public final /* synthetic */ AiChatModel c;

    public /* synthetic */ r8(AiVoiceChatActivity$b aiVoiceChatActivity$b, StringBuilder sb, AiChatModel aiChatModel) {
        this.a = aiVoiceChatActivity$b;
        this.b = sb;
        this.c = aiChatModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiVoiceChatActivity$b.b(this.a, this.b, this.c);
    }
}
