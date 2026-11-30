package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiMeetingSummaryActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class w7 implements Runnable {
    public final /* synthetic */ AiMeetingSummaryActivity$a a;
    public final /* synthetic */ StringBuilder b;

    public /* synthetic */ w7(AiMeetingSummaryActivity$a aiMeetingSummaryActivity$a, StringBuilder sb) {
        this.a = aiMeetingSummaryActivity$a;
        this.b = sb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingSummaryActivity$a.a(this.a, this.b);
    }
}
