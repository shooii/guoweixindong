package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.rz2.d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$f implements rz2.d {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$f(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    @Override // defpackage.rz2.d
    public void a(String str, String str2, String str3) {
        SubtitleTranslationActivity.l1(this.a, str2, false);
        SubtitleTranslationActivity.m1(this.a, str3, false);
    }

    @Override // defpackage.rz2.d
    public void b(String str, String str2) {
        SubtitleTranslationActivity.l1(this.a, str, true);
        SubtitleTranslationActivity.m1(this.a, str2, true);
    }
}
