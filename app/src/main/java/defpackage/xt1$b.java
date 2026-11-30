package defpackage;

import androidx.lifecycle.g$a;
import androidx.lifecycle.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xt1$b implements i {
    public final /* synthetic */ iu1 a;
    public final /* synthetic */ xt1 b;

    public xt1$b(xt1 xt1Var, iu1 iu1Var) {
        this.b = xt1Var;
        this.a = iu1Var;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        if (this.b.S()) {
            return;
        }
        uk2Var.getLifecycle().c(this);
        if (va5.N(this.a.O())) {
            this.b.O(this.a);
        }
    }
}
