package androidx.lifecycle;

import defpackage.ob4;
import defpackage.uk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r implements i {
    public final ob4 a;

    public r(ob4 ob4Var) {
        ob4Var.getClass();
        this.a = ob4Var;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a != g$a.ON_CREATE) {
            bl3.a("Next event must be ON_CREATE, it was ", g_a);
        } else {
            uk2Var.getLifecycle().c(this);
            this.a.e();
        }
    }
}
