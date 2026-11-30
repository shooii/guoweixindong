package defpackage;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class xk implements View$OnClickListener {
    public final /* synthetic */ yk a;
    public final /* synthetic */ int b;

    public /* synthetic */ xk(yk ykVar, int i) {
        this.a = ykVar;
        this.b = i;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        yk.z(this.a, this.b, view);
    }
}
