package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wp3 implements vd4 {
    public zr1 a;
    public pz4 b;
    public g25 c;

    public wp3(String str, String str2) {
        this.a = new zr1$b().W(str2).y0(str).P();
    }

    @Override // defpackage.vd4
    public void a(op3 op3Var) {
        c();
        long jE = this.b.e();
        long jF = this.b.f();
        if (jE == -9223372036854775807L || jF == -9223372036854775807L) {
            return;
        }
        zr1 zr1Var = this.a;
        if (jF != zr1Var.t) {
            zr1 zr1VarP = zr1Var.b().C0(jF).P();
            this.a = zr1VarP;
            this.c.g(zr1VarP);
        }
        int iA = op3Var.a();
        this.c.a(op3Var, iA);
        this.c.b(jE, 1, iA, 0, null);
    }

    @Override // defpackage.vd4
    public void b(pz4 pz4Var, pd1 pd1Var, i45$d i45_d) {
        this.b = pz4Var;
        i45_d.a();
        g25 g25VarQ = pd1Var.q(i45_d.c(), 5);
        this.c = g25VarQ;
        g25VarQ.g(this.a);
    }

    public final void c() {
        fw3.n(this.b);
        f85.h(this.c);
    }
}
