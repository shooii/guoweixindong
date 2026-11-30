package defpackage;

import net.bitdynamic.bitdynamicapp.view.SubtitleTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class dr4 implements Runnable {
    public final /* synthetic */ SubtitleTranslationActivity a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ dr4(SubtitleTranslationActivity subtitleTranslationActivity, boolean z) {
        this.a = subtitleTranslationActivity;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SubtitleTranslationActivity.P0(this.a, this.b);
    }
}
