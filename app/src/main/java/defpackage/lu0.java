package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class lu0 implements d70$a {
    public final /* synthetic */ View a;
    public final /* synthetic */ qu0 b;
    public final /* synthetic */ qu0$a c;
    public final /* synthetic */ sk4$c d;

    public /* synthetic */ lu0(View view, qu0 qu0Var, qu0$a qu0_a, sk4$c sk4_c) {
        this.a = view;
        this.b = qu0Var;
        this.c = qu0_a;
        this.d = sk4_c;
    }

    @Override // defpackage.d70$a
    public final void onCancel() {
        qu0.x(this.a, this.b, this.c, this.d);
    }
}
