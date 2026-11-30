package defpackage;

import android.view.View;
import android.view.View$OnClickListener;
import net.bitdynamic.bitdynamicapp.view.CallInitActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class gw implements View$OnClickListener {
    public final /* synthetic */ CallInitActivity a;

    public /* synthetic */ gw(CallInitActivity callInitActivity) {
        this.a = callInitActivity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        CallInitActivity.Q0(this.a, view);
    }
}
