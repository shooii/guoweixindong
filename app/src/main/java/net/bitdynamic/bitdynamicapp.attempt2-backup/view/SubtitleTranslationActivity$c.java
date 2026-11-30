package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.e34$b;
import defpackage.er4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$c implements e34$b {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$c(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    public static /* synthetic */ void c(SubtitleTranslationActivity$c subtitleTranslationActivity$c) {
        subtitleTranslationActivity$c.d();
    }

    private /* synthetic */ void d() {
        SubtitleTranslationActivity.j1(this.a).g();
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        if (SubtitleTranslationActivity.j1(this.a) == null) {
            return;
        }
        SubtitleTranslationActivity.j1(this.a).f();
        this.a.runOnUiThread(new er4(this));
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SubtitleTranslationActivity subtitleTranslationActivity = this.a;
        String strTrim = str.trim();
        if (str2.startsWith("zh")) {
            str2 = "cn";
        }
        SubtitleTranslationActivity.q1(subtitleTranslationActivity, strTrim, str2);
    }
}
