package defpackage;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class h01 implements View$OnClickListener {
    public final /* synthetic */ k01 a;
    public final /* synthetic */ int b;

    public /* synthetic */ h01(k01 k01Var, int i) {
        this.a = k01Var;
        this.b = i;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        k01.b(this.a, this.b, view);
    }
}
