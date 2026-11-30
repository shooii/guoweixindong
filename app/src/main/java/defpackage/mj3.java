package defpackage;

import android.view.View;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class mj3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ View b;

    public /* synthetic */ mj3(OfflineTranslationActivity offlineTranslationActivity, View view) {
        this.a = offlineTranslationActivity;
        this.b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.g1(this.a, this.b);
    }
}
