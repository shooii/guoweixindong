package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.g85;
import defpackage.u6;
import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$g extends TimerTask {
    public final /* synthetic */ int a;
    public final /* synthetic */ AiMeetingDetailActivity b;

    public AiMeetingDetailActivity$g(AiMeetingDetailActivity aiMeetingDetailActivity, int i) {
        this.b = aiMeetingDetailActivity;
        this.a = i;
    }

    public static /* synthetic */ void a(AiMeetingDetailActivity$g aiMeetingDetailActivity.g, int i) {
        aiMeetingDetailActivity.g.b(i);
    }

    public final /* synthetic */ void b(int i) {
        int currentPosition = AiMeetingDetailActivity.q1(this.b).getCurrentPosition();
        AiMeetingDetailActivity.t1(this.b).setProgress(currentPosition / i);
        AiMeetingDetailActivity.y1(this.b).setText(g85.i(currentPosition / 1000));
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        try {
            if (AiMeetingDetailActivity.q1(this.b) == null || !AiMeetingDetailActivity.q1(this.b).isPlaying()) {
                return;
            }
            this.b.runOnUiThread(new u6(this, this.a));
        } catch (Exception e) {
            e.toString();
            cancel();
        }
    }
}
