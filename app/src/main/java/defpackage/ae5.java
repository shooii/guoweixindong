package defpackage;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class ae5 implements View$OnClickListener {
    public final /* synthetic */ be5 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ int c;

    public /* synthetic */ ae5(be5 be5Var, View view, int i) {
        this.a = be5Var;
        this.b = view;
        this.c = i;
    }

    @Override // android.view.View$OnClickListener
    public final void onClick(View view) {
        be5.P1(this.a, this.b, this.c, view);
    }
}
