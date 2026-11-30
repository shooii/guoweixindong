package defpackage;

import net.bitdynamic.bitdynamicapp.model.SherpaModelInfo;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class tj3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ SherpaModelInfo b;

    public /* synthetic */ tj3(OfflineTranslationActivity offlineTranslationActivity, SherpaModelInfo sherpaModelInfo) {
        this.a = offlineTranslationActivity;
        this.b = sherpaModelInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.h1(this.a, this.b);
    }
}
