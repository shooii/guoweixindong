package defpackage;

import android.view.View;
import android.view.View$OnLayoutChangeListener;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class qk3 implements View$OnLayoutChangeListener {
    public final /* synthetic */ OfflineTranslationActivity a;

    public /* synthetic */ qk3(OfflineTranslationActivity offlineTranslationActivity) {
        this.a = offlineTranslationActivity;
    }

    @Override // android.view.View$OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        OfflineTranslationActivity.n1(this.a, view, i, i2, i3, i4, i5, i6, i7, i8);
    }
}
