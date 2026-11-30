package defpackage;

import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class vj3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ vj3(OfflineTranslationActivity offlineTranslationActivity, boolean z) {
        this.a = offlineTranslationActivity;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.Q0(this.a, this.b);
    }
}
