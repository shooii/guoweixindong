package defpackage;

import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity$c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class zj3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ OfflineTranslationActivity$c c;

    public /* synthetic */ zj3(OfflineTranslationActivity offlineTranslationActivity, String str, OfflineTranslationActivity$c offlineTranslationActivity$c) {
        this.a = offlineTranslationActivity;
        this.b = str;
        this.c = offlineTranslationActivity$c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.Y0(this.a, this.b, this.c);
    }
}
