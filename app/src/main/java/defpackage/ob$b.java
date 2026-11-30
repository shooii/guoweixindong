package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$b implements dl3 {
    public final /* synthetic */ ob a;

    public ob$b(ob obVar) {
        this.a = obVar;
    }

    @Override // defpackage.dl3
    public gh5 a(View view, gh5 gh5Var) {
        int iK = gh5Var.k();
        int iD1 = this.a.d1(gh5Var, null);
        if (iK != iD1) {
            gh5Var = gh5Var.o(gh5Var.i(), iD1, gh5Var.j(), gh5Var.h());
        }
        return va5.R(view, gh5Var);
    }
}
