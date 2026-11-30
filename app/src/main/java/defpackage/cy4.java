package defpackage;

import net.bitdynamic.bitdynamicapp.view.TextTranslationActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class cy4 implements Runnable {
    public final /* synthetic */ TextTranslationActivity$a a;
    public final /* synthetic */ CharSequence b;

    public /* synthetic */ cy4(TextTranslationActivity$a textTranslationActivity$a, CharSequence charSequence) {
        this.a = textTranslationActivity$a;
        this.b = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TextTranslationActivity$a.a(this.a, this.b);
    }
}
