package defpackage;

import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class bk3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ bk3(OfflineTranslationActivity offlineTranslationActivity, int i) {
        this.a = offlineTranslationActivity;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.u1(this.a, this.b);
    }
}
