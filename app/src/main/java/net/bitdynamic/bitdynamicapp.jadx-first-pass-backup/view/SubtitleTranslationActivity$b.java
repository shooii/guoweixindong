package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.text.TextUtils;
import defpackage.bx4.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$b implements bx4.b {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$b(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    @Override // defpackage.bx4.b
    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        SubtitleTranslationActivity.l1(this.a, str2, false);
        SubtitleTranslationActivity.p1(this.a, str2);
    }

    @Override // defpackage.bx4.b
    public void b(String str, String str2) {
        SubtitleTranslationActivity.l1(this.a, str2, true);
    }

    @Override // defpackage.bx4.b
    public void onError(int i, String str) {
    }
}
