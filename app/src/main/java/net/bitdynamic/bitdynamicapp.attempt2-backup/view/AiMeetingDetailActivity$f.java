package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$f implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$f(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (AiMeetingDetailActivity.l1(this.a) != null) {
                AiMeetingDetailActivity.r1(this.a).setUseTranscriptionSpeechText(AiMeetingDetailActivity.l1(this.a).getDuration() - AiMeetingDetailActivity.v1(this.a));
                zo3.l(AiMeetingDetailActivity.r1(this.a));
                this.a.V0.postDelayed(this, 5000L);
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.a.V0.postDelayed(this, 5000L);
        }
    }
}
