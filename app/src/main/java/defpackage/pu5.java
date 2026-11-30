package defpackage;

import android.app.Dialog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class pu5 extends ms5 {
    public final /* synthetic */ Dialog a;
    public final /* synthetic */ tu5 b;

    public pu5(tu5 tu5Var, Dialog dialog) {
        this.b = tu5Var;
        this.a = dialog;
    }

    @Override // defpackage.ms5
    public final void a() {
        wu5.r(this.b.b);
        if (this.a.isShowing()) {
            this.a.dismiss();
        }
    }
}
