package defpackage;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class jl3 implements View$OnClickListener {
    public final /* synthetic */ nl3 a;
    public final /* synthetic */ pl3 b;

    public /* synthetic */ jl3(nl3 nl3Var, pl3 pl3Var) {
        this.a = nl3Var;
        this.b = pl3Var;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        nl3.a(this.a, this.b, view);
    }
}
