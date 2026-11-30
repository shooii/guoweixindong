package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.View$OnTouchListener;
import net.bitdynamic.bitdynamicapp.view.OfflineTranslationActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class kj3 implements View$OnTouchListener {
    public final /* synthetic */ OfflineTranslationActivity a;
    public final /* synthetic */ int b;

    public /* synthetic */ kj3(OfflineTranslationActivity offlineTranslationActivity, int i) {
        this.a = offlineTranslationActivity;
        this.b = i;
    }

    @Override // android.view.View$OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        return OfflineTranslationActivity.U0(this.a, this.b, view, motionEvent);
    }
}
