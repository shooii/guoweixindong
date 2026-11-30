package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.e34$b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$d implements e34$b {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$d(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    @Override // defpackage.e34$b
    public void a(String str, String str2) {
        SubtitleTranslationActivity.l1(this.a, str, false);
        SubtitleTranslationActivity.p1(this.a, str);
    }

    @Override // defpackage.e34$b
    public void b(String str, String str2) {
        SubtitleTranslationActivity.l1(this.a, str, true);
    }
}
