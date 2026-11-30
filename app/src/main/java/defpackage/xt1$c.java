package defpackage;

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xt1$c extends qt1$k {
    public final /* synthetic */ ws1 a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ xt1 c;

    public xt1$c(xt1 xt1Var, ws1 ws1Var, FrameLayout frameLayout) {
        this.c = xt1Var;
        this.a = ws1Var;
        this.b = frameLayout;
    }

    @Override // defpackage.qt1$k
    public void m(qt1 qt1Var, ws1 ws1Var, View view, Bundle bundle) {
        if (ws1Var == this.a) {
            qt1Var.p1(this);
            this.c.z(view, this.b);
        }
    }
}
