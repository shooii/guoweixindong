package defpackage;

import java.util.List;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class oj3 implements Runnable {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ List b;

    public /* synthetic */ oj3(OfflineTranslationActivity offlineTranslationActivity, List list) {
        this.a = offlineTranslationActivity;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OfflineTranslationActivity.t1(this.a, this.b);
    }
}
