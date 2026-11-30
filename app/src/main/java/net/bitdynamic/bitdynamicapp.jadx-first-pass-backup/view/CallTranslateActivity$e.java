package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.b04.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CallTranslateActivity$e implements b04.b {
    public final /* synthetic */ CallTranslateActivity a;

    public CallTranslateActivity$e(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    @Override // defpackage.b04.b
    public void a(String str, String str2) {
        CallTranslateActivity.C1(this.a, true);
        CallTranslateActivity.J1(this.a, str2, "");
    }

    @Override // defpackage.b04.b
    public void b(String str, String str2) {
        CallTranslateActivity.C1(this.a, false);
        CallTranslateActivity.H1(this.a, str2, "");
    }

    @Override // defpackage.b04.b
    public void c(String str, String str2) {
        CallTranslateActivity.D1(this.a, true);
        CallTranslateActivity.J1(this.a, "", str2);
    }

    @Override // defpackage.b04.b
    public void d(String str, String str2) {
        CallTranslateActivity.D1(this.a, false);
        CallTranslateActivity.H1(this.a, "", str2);
    }
}
