package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class nf5$c implements nf5$b {
    public final pd1 a;
    public final g25 b;
    public final of5 c;
    public final zr1 d;
    public final int e;
    public long f;
    public int g;
    public long h;

    public nf5$c(pd1 pd1Var, g25 g25Var, of5 of5Var, String str, int i) throws rp3 {
        this.a = pd1Var;
        this.b = g25Var;
        this.c = of5Var;
        int i2 = (of5Var.b * of5Var.f) / 8;
        if (of5Var.e != i2) {
            throw rp3.createForMalformedContainer("Expected block size: " + i2 + "; got: " + of5Var.e, null);
        }
        int i3 = of5Var.c;
        int i4 = i3 * i2 * 8;
        int iMax = Math.max(i2, (i3 * i2) / 10);
        this.e = iMax;
        this.d = new zr1$b().W("audio/wav").y0(str).S(i4).t0(i4).o0(iMax).T(of5Var.b).z0(of5Var.c).s0(i).P();
    }

    @Override // defpackage.nf5$b
    public void a(int i, long j) {
        qf5 qf5Var = new qf5(this.c, 1, i, j);
        this.a.j(qf5Var);
        this.b.g(this.d);
        this.b.e(qf5Var.h());
    }

    @Override // defpackage.nf5$b
    public void b(long j) {
        this.f = j;
        this.g = 0;
        this.h = 0L;
    }

    @Override // defpackage.nf5$b
    public boolean c(od1 od1Var, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.g) < (i2 = this.e)) {
            int iD = this.b.d(od1Var, (int) Math.min(i2 - i, j2), true);
            if (iD == -1) {
                j2 = 0;
            } else {
                this.g += iD;
                j2 -= (long) iD;
            }
        }
        of5 of5Var = this.c;
        int i3 = of5Var.e;
        int i4 = this.g / i3;
        if (i4 > 0) {
            long jY0 = this.f + f85.Y0(this.h, 1000000L, of5Var.c);
            int i5 = i4 * i3;
            int i6 = this.g - i5;
            this.b.b(jY0, 1, i5, i6, null);
            this.h += (long) i4;
            this.g = i6;
        }
        return j2 <= 0;
    }
}
