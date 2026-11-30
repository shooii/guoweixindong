package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class y5 implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity a;
    public final /* synthetic */ cj2 b;

    public /* synthetic */ y5(AiMeetingDetailActivity aiMeetingDetailActivity, cj2 cj2Var) {
        this.a = aiMeetingDetailActivity;
        this.b = cj2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingDetailActivity.V0(this.a, this.b);
    }
}
