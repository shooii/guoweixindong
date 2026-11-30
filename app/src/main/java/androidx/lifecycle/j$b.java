package androidx.lifecycle;

import defpackage.tk2;
import defpackage.uk2;
import defpackage.yk2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j$b {
    public g$b a;
    public i b;

    public j$b(tk2 tk2Var, g$b g_b) {
        g_b.getClass();
        tk2Var.getClass();
        this.b = yk2.f(tk2Var);
        this.a = g_b;
    }

    public final void a(uk2 uk2Var, g$a g_a) {
        g_a.getClass();
        g$b targetState = g_a.getTargetState();
        this.a = j.k.a(this.a, targetState);
        i iVar = this.b;
        uk2Var.getClass();
        iVar.e(uk2Var, g_a);
        this.a = targetState;
    }

    public final g$b b() {
        return this.a;
    }
}
