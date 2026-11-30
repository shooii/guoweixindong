package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class st$i implements st$f {
    public final int a;
    public final int b;
    public final op3 c;

    public st$i(f23$c f23_c, zr1 zr1Var) {
        op3 op3Var = f23_c.b;
        this.c = op3Var;
        op3Var.f0(12);
        int iU = op3Var.U();
        if ("audio/raw".equals(zr1Var.o)) {
            int iI0 = f85.i0(zr1Var.I, zr1Var.G);
            if (iU % iI0 != 0) {
                nn2.h("BoxParsers", "Audio sample size mismatch. stsd sample size: " + iI0 + ", stsz sample size: " + iU);
                iU = iI0;
            }
        }
        this.a = iU == 0 ? -1 : iU;
        this.b = op3Var.U();
    }

    @Override // defpackage.st$f
    public int a() {
        int i = this.a;
        return i == -1 ? this.c.U() : i;
    }

    @Override // defpackage.st$f
    public int b() {
        return this.a;
    }

    @Override // defpackage.st$f
    public int c() {
        return this.b;
    }
}
