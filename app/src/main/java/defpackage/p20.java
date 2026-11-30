package defpackage;

import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class p20 implements mf4$e {
    public static final p20 a = new p20();

    @Override // defpackage.mf4$e
    public void a(Size size, j75 j75Var, mf4$b mf4_b) {
        mf4 mf4VarA = j75Var.A(null);
        bi0 bi0VarF0 = ln3.f0();
        int iP = mf4.b().p();
        if (mf4VarA != null) {
            iP = mf4VarA.p();
            mf4_b.b(mf4VarA.c());
            mf4_b.d(mf4VarA.l());
            mf4_b.c(mf4VarA.j());
            bi0VarF0 = mf4VarA.g();
        }
        mf4_b.u(bi0VarF0);
        if (j75Var instanceof yw3) {
            zw3.b(size, mf4_b);
        }
        k20 k20Var = new k20(j75Var);
        mf4_b.z(k20Var.g0(iP));
        mf4_b.f(k20Var.h0(l40.b()));
        mf4_b.k(k20Var.k0(l30.b()));
        mf4_b.e(m70.e(k20Var.j0(t00.c())));
        mf4_b.A(j75Var.v());
        mf4_b.x(j75Var.B());
        g33 g33VarH0 = g33.h0();
        g33VarH0.I(k20.V, k20Var.i0(null));
        g33VarH0.I(k20.Q, Long.valueOf(k20Var.l0(-1L)));
        mf4_b.g(g33VarH0);
        mf4_b.g(k20Var.f0());
    }
}
