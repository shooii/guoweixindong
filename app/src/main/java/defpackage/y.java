package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.AMapLiteActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class y implements View$OnClickListener {
    public final /* synthetic */ AMapLiteActivity a;
    public final /* synthetic */ mm0 b;

    public /* synthetic */ y(AMapLiteActivity aMapLiteActivity, mm0 mm0Var) {
        this.a = aMapLiteActivity;
        this.b = mm0Var;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        AMapLiteActivity.P0(this.a, this.b, view);
    }
}
