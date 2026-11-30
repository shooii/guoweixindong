package defpackage;

import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xi5 extends pd {
    public xi5(int i, n84 n84Var) {
        super(i, n84Var);
    }

    public void d(c cVar) {
        if (e(cVar.L())) {
            super.b(cVar);
        } else {
            this.d.a(cVar);
        }
    }

    public final boolean e(v62 v62Var) {
        f30 f30VarA = h30.a(v62Var);
        if (f30VarA == null) {
            return false;
        }
        return (f30VarA.h() == a30.LOCKED_FOCUSED || f30VarA.h() == a30.PASSIVE_FOCUSED) && f30VarA.k() == y20.CONVERGED && f30VarA.i() == c30.CONVERGED;
    }
}
