package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.e34$b;
import defpackage.r6;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$a implements e34$b {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$a(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    public static /* synthetic */ void c(AiMeetingDetailActivity$a aiMeetingDetailActivity$a) {
        aiMeetingDetailActivity$a.d();
    }

    private /* synthetic */ void d() {
        AiMeetingDetailActivity.C1(this.a).g();
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        AiMeetingDetailActivity.C1(this.a).f();
        this.a.runOnUiThread(new r6(this));
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        AiMeetingDetailActivity.F1(this.a, str.trim(), false);
    }
}
