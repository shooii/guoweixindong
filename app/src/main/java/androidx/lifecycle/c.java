package androidx.lifecycle;

import defpackage.a53;
import defpackage.uk2;
import defpackage.vt0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c implements i {
    public final vt0 a;
    public final i b;

    public c(vt0 vt0Var, i iVar) {
        vt0Var.getClass();
        this.a = vt0Var;
        this.b = iVar;
    }

    @Override // androidx.lifecycle.i
    public void e(uk2 uk2Var, g$a g_a) {
        uk2Var.getClass();
        g_a.getClass();
        switch (c$a.a[g_a.ordinal()]) {
            case 1:
                this.a.R(uk2Var);
                break;
            case 2:
                this.a.onStart(uk2Var);
                break;
            case 3:
                this.a.onResume(uk2Var);
                break;
            case 4:
                this.a.onPause(uk2Var);
                break;
            case 5:
                this.a.onStop(uk2Var);
                break;
            case 6:
                this.a.onDestroy(uk2Var);
                break;
            case 7:
                xm5.a("ON_ANY must not been send by anybody");
                return;
            default:
                throw new a53();
        }
        i iVar = this.b;
        if (iVar != null) {
            iVar.e(uk2Var, g_a);
        }
    }
}
