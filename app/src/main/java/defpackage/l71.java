package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class l71 implements jx0 {
    public final char a;

    public l71(char c) {
        this.a = c;
    }

    @Override // defpackage.jx0
    public void a(fx4 fx4Var, fx4 fx4Var2, int i) {
        b53 fp4Var;
        String strValueOf = String.valueOf(d());
        if (i == 1) {
            fp4Var = new k71(strValueOf);
        } else {
            fp4Var = new fp4(strValueOf + strValueOf);
        }
        b53 b53VarE = fx4Var.e();
        while (b53VarE != null && b53VarE != fx4Var2) {
            b53 b53VarE2 = b53VarE.e();
            fp4Var.b(b53VarE);
            b53VarE = b53VarE2;
        }
        fx4Var.h(fp4Var);
    }

    @Override // defpackage.jx0
    public char b() {
        return this.a;
    }

    @Override // defpackage.jx0
    public int c() {
        return 1;
    }

    @Override // defpackage.jx0
    public char d() {
        return this.a;
    }

    @Override // defpackage.jx0
    public int e(kx0 kx0Var, kx0 kx0Var2) {
        if ((kx0Var.a() || kx0Var2.c()) && kx0Var2.b() % 3 != 0 && (kx0Var.b() + kx0Var2.b()) % 3 == 0) {
            return 0;
        }
        return (kx0Var.length() < 2 || kx0Var2.length() < 2) ? 1 : 2;
    }
}
