package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class d6 implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity a;
    public final /* synthetic */ float b;

    public /* synthetic */ d6(AiMeetingDetailActivity aiMeetingDetailActivity, float f) {
        this.a = aiMeetingDetailActivity;
        this.b = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingDetailActivity.f1(this.a, this.b);
    }
}
