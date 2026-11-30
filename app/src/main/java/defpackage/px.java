package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.CallTranslateActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class px implements View$OnClickListener {
    public final /* synthetic */ CallTranslateActivity a;

    public /* synthetic */ px(CallTranslateActivity callTranslateActivity) {
        this.a = callTranslateActivity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        CallTranslateActivity.s1(this.a, view);
    }
}
