package defpackage;

import net.bitdynamic.bitdynamicapp.view.TextTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class by4 implements Runnable {
    public final /* synthetic */ TextTranslationActivity a;
    public final /* synthetic */ String b;

    public /* synthetic */ by4(TextTranslationActivity textTranslationActivity, String str) {
        this.a = textTranslationActivity;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextTranslationActivity.L0(this.a, this.b);
    }
}
