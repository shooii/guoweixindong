package defpackage;

import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class fk3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ OfflineTranslationActivity$c b;
    public final /* synthetic */ String c;

    public /* synthetic */ fk3(OfflineTranslationActivity offlineTranslationActivity, OfflineTranslationActivity$c offlineTranslationActivity$c, String str) {
        this.a = offlineTranslationActivity;
        this.b = offlineTranslationActivity$c;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.k1(this.a, this.b, this.c);
    }
}
