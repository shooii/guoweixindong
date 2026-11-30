package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiVoiceChatActivity$f implements Runnable {
    public final /* synthetic */ AiVoiceChatActivity a;

    public AiVoiceChatActivity$f(AiVoiceChatActivity aiVoiceChatActivity) {
        this.a = aiVoiceChatActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (AiVoiceChatActivity.j1(this.a) != null) {
                AiVoiceChatActivity.j1(this.a).setUseTranscriptionSpeechText(AiVoiceChatActivity.n1(this.a) - AiVoiceChatActivity.d1(this.a));
                zo3.j(AiVoiceChatActivity.j1(this.a));
                AiVoiceChatActivity.e1(this.a).postDelayed(this, 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
            AiVoiceChatActivity.e1(this.a).postDelayed(this, 5000L);
        }
    }
}
