package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.e34.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiMeetingDetailActivity$e implements e34.b {
    public final /* synthetic */ AiMeetingDetailActivity a;

    public AiMeetingDetailActivity$e(AiMeetingDetailActivity aiMeetingDetailActivity) {
        this.a = aiMeetingDetailActivity;
    }

    @Override // defpackage.e34.b
    public void a(String str, String str2) {
        if (AiMeetingDetailActivity.l1(this.a) == null || TextUtils.isEmpty(str)) {
            return;
        }
        AiMeetingDetailActivity.F1(this.a, str, false);
    }

    @Override // defpackage.e34.b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AiMeetingDetailActivity.F1(this.a, str, true);
    }
}
