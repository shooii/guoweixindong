package defpackage;

import net.bitdynamic.bitdynamicapp.view.AiMeetingDetailActivity$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class s6 implements Runnable {
    public final /* synthetic */ AiMeetingDetailActivity$b a;
    public final /* synthetic */ String b;

    public /* synthetic */ s6(AiMeetingDetailActivity$b aiMeetingDetailActivity$b, String str) {
        this.a = aiMeetingDetailActivity$b;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AiMeetingDetailActivity$b.b(this.a, this.b);
    }
}
