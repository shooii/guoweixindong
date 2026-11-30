package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.rz2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$e implements rz2$a {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$e(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    @Override // defpackage.rz2$a
    public void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SubtitleTranslationActivity.l1(this.a, str, true);
    }

    @Override // defpackage.rz2$a
    public void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        SubtitleTranslationActivity.l1(this.a, str, false);
        SubtitleTranslationActivity.p1(this.a, str);
    }
}
