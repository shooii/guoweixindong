package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ka5 extends qv4 {
    public final op3 b;
    public final op3 c;
    public int d;
    public boolean e;
    public boolean f;
    public int g;

    public ka5(g25 g25Var) {
        super(g25Var);
        this.b = new op3(o33.a);
        this.c = new op3(4);
    }

    @Override // defpackage.qv4
    public boolean b(op3 op3Var) throws qv4$a {
        int iQ = op3Var.Q();
        int i = (iQ >> 4) & 15;
        int i2 = iQ & 15;
        if (i2 == 7) {
            this.g = i;
            return i != 5;
        }
        throw new qv4$a("Video format not supported: " + i2);
    }

    @Override // defpackage.qv4
    public boolean c(op3 op3Var, long j) {
        int iQ = op3Var.Q();
        long jA = j + (((long) op3Var.A()) * 1000);
        if (iQ == 0 && !this.e) {
            op3 op3Var2 = new op3(new byte[op3Var.a()]);
            op3Var.u(op3Var2.f(), 0, op3Var.a());
            el elVarB = el.b(op3Var2);
            this.d = elVarB.b;
            this.a.g(new zr1$b().W("video/x-flv").y0("video/avc").U(elVarB.l).D0(elVarB.c).h0(elVarB.d).u0(elVarB.k).k0(elVarB.a).P());
            this.e = true;
            return false;
        }
        if (iQ != 1 || !this.e) {
            return false;
        }
        int i = this.g == 1 ? 1 : 0;
        if (!this.f && i == 0) {
            return false;
        }
        byte[] bArrF = this.c.f();
        bArrF[0] = 0;
        bArrF[1] = 0;
        bArrF[2] = 0;
        int i2 = 4 - this.d;
        int i3 = 0;
        while (op3Var.a() > 0) {
            op3Var.u(this.c.f(), i2, this.d);
            this.c.f0(0);
            int iU = this.c.U();
            this.b.f0(0);
            this.a.a(this.b, 4);
            this.a.a(op3Var, iU);
            i3 = i3 + 4 + iU;
        }
        this.a.b(jA, i, i3, 0, null);
        this.f = true;
        return true;
    }
}
