package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.bx4$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$c implements bx4$b {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$c(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    @Override // defpackage.bx4$b
    public void a(String str, String str2) {
        AiMeetingDetailActivity.F1(this.a, str2, false);
    }

    @Override // defpackage.bx4$b
    public void b(String str, String str2) {
        AiMeetingDetailActivity.F1(this.a, str2, true);
    }

    @Override // defpackage.bx4$b
    public void onError(int i, String str) {
    }
}
