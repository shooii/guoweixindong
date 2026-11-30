package defpackage;

import android.app.Activity;
import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class zj0 implements View$OnClickListener {
    public final /* synthetic */ ak0 a;
    public final /* synthetic */ Activity b;

    public /* synthetic */ zj0(ak0 ak0Var, Activity activity) {
        this.a = ak0Var;
        this.b = activity;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        ak0.a(this.a, this.b, view);
    }
}
