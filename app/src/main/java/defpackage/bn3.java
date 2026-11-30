package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class bn3 {
    public static boolean[] a = new boolean[3];

    public static void a(wi0 wi0Var, al2 al2Var, vi0 vi0Var) {
        vi0Var.t = -1;
        vi0Var.u = -1;
        vi0$b vi0_b = wi0Var.Z[0];
        vi0$b vi0_b2 = vi0$b.WRAP_CONTENT;
        if (vi0_b != vi0_b2 && vi0Var.Z[0] == vi0$b.MATCH_PARENT) {
            int i = vi0Var.O.g;
            int iU = wi0Var.U() - vi0Var.Q.g;
            ti0 ti0Var = vi0Var.O;
            ti0Var.i = al2Var.q(ti0Var);
            ti0 ti0Var2 = vi0Var.Q;
            ti0Var2.i = al2Var.q(ti0Var2);
            al2Var.f(vi0Var.O.i, i);
            al2Var.f(vi0Var.Q.i, iU);
            vi0Var.t = 2;
            vi0Var.L0(i, iU);
        }
        if (wi0Var.Z[1] == vi0_b2 || vi0Var.Z[1] != vi0$b.MATCH_PARENT) {
            return;
        }
        int i2 = vi0Var.P.g;
        int iV = wi0Var.v() - vi0Var.R.g;
        ti0 ti0Var3 = vi0Var.P;
        ti0Var3.i = al2Var.q(ti0Var3);
        ti0 ti0Var4 = vi0Var.R;
        ti0Var4.i = al2Var.q(ti0Var4);
        al2Var.f(vi0Var.P.i, i2);
        al2Var.f(vi0Var.R.i, iV);
        if (vi0Var.l0 > 0 || vi0Var.T() == 8) {
            ti0 ti0Var5 = vi0Var.S;
            ti0Var5.i = al2Var.q(ti0Var5);
            al2Var.f(vi0Var.S.i, vi0Var.l0 + i2);
        }
        vi0Var.u = 2;
        vi0Var.b1(i2, iV);
    }

    public static final boolean b(int i, int i2) {
        return (i & i2) == i2;
    }
}
