package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiVoiceChatActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class q8 implements Runnable {
    public final /* synthetic */ AiVoiceChatActivity$b a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ q8(AiVoiceChatActivity$b aiVoiceChatActivity$b, String str, String str2) {
        this.a = aiVoiceChatActivity$b;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiVoiceChatActivity$b.c(this.a, this.b, this.c);
    }
}
