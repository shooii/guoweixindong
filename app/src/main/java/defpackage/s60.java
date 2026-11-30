package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class s60 implements r60 {
    public final y50 a;
    public final c40 b;
    public final k75 c;
    public final pn4 d;

    public s60(y50 y50Var, c40 c40Var, k75 k75Var, pn4 pn4Var) {
        y50Var.getClass();
        c40Var.getClass();
        k75Var.getClass();
        pn4Var.getClass();
        this.a = y50Var;
        this.b = c40Var;
        this.c = k75Var;
        this.d = pn4Var;
    }

    public static /* synthetic */ q60 d(s60 s60Var, b50 b50Var, b50 b50Var2, k3 k3Var, k3 k3Var2, uh0 uh0Var, uh0 uh0Var2, int i, Object obj) {
        if ((i & 2) != 0) {
            b50Var2 = null;
        }
        if ((i & 8) != 0) {
            k3Var2 = null;
        }
        if ((i & 16) != 0) {
            uh0Var = uh0.d;
        }
        if ((i & 32) != 0) {
            uh0Var2 = uh0.d;
        }
        return s60Var.c(b50Var, b50Var2, k3Var, k3Var2, uh0Var, uh0Var2);
    }

    @Override // defpackage.r60
    public q60 a(String str) {
        str.getClass();
        b50 b50VarL = this.a.l(str);
        b50VarL.getClass();
        return d(this, b50VarL, null, new k3(b50VarL.l(), x30.a()), null, null, null, 58, null);
    }

    @Override // defpackage.r60
    public q60 b(b50 b50Var, b50 b50Var2, k3 k3Var, k3 k3Var2, uh0 uh0Var, uh0 uh0Var2) {
        b50Var.getClass();
        k3Var.getClass();
        uh0Var.getClass();
        uh0Var2.getClass();
        return c(b50Var, b50Var2, k3Var, k3Var2, uh0Var, uh0Var2);
    }

    public final q60 c(b50 b50Var, b50 b50Var2, k3 k3Var, k3 k3Var2, uh0 uh0Var, uh0 uh0Var2) {
        return new q60(b50Var, b50Var2, k3Var, k3Var2, uh0Var, uh0Var2, this.b, this.d, this.c);
    }
}
