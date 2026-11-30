package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity$g;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class u6 implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity$g a;
    public final /* synthetic */ int b;

    public /* synthetic */ u6(AiMeetingDetailActivity$g aiMeetingDetailActivity$g, int i) {
        this.a = aiMeetingDetailActivity$g;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingDetailActivity$g.a(this.a, this.b);
    }
}
