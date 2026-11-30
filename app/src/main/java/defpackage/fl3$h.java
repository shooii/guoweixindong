package defpackage;

import androidx.lifecycle.g;
import androidx.lifecycle.g$a;
import androidx.lifecycle.i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl3$h implements i, c70 {
    public final g a;
    public final el3 b;
    public c70 c;
    public final /* synthetic */ fl3 d;

    public fl3$h(fl3 fl3Var, g gVar, el3 el3Var) {
        gVar.getClass();
        el3Var.getClass();
        this.d = fl3Var;
        this.a = gVar;
        this.b = el3Var;
        gVar.a(this);
    }

    @Override // defpackage.c70
    public void cancel() {
        this.a.c(this);
        this.b.i(this);
        c70 c70Var = this.c;
        if (c70Var != null) {
            c70Var.cancel();
        }
        this.c = null;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        if (g_a == g$a.ON_START) {
            this.c = this.d.i(this.b);
            return;
        }
        if (g_a != g$a.ON_STOP) {
            if (g_a == g$a.ON_DESTROY) {
                cancel();
            }
        } else {
            c70 c70Var = this.c;
            if (c70Var != null) {
                c70Var.cancel();
            }
        }
    }
}
