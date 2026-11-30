package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.zo3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$h implements Runnable {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$h(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            SubtitleTranslationActivity.h1(this.a).setUsedTranslateDuration(SubtitleTranslationActivity.i1(this.a) - SubtitleTranslationActivity.f1(this.a));
            zo3.s(SubtitleTranslationActivity.h1(this.a));
            SubtitleTranslationActivity.g1(this.a).postDelayed(this, 5000L);
        } catch (Exception e) {
            SubtitleTranslationActivity.g1(this.a).postDelayed(this, 5000L);
            e.printStackTrace();
        }
    }
}
