package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class eq1$b implements jq$f {
    public final lq1 a;
    public final int b;
    public final hq1$a c;

    public eq1$b(lq1 lq1Var, int i) {
        this.a = lq1Var;
        this.b = i;
        this.c = new hq1$a();
    }

    @Override // defpackage.jq$f
    public jq$e a(od1 od1Var, long j) {
        long position = od1Var.getPosition();
        long jC = c(od1Var);
        long j2 = od1Var.j();
        od1Var.k(Math.max(6, this.a.c));
        long jC2 = c(od1Var);
        long j3 = od1Var.j();
        if (jC > j || jC2 <= j) {
            return jC2 <= j ? jq$e.f(jC2, j3) : jq$e.d(jC, position);
        }
        return jq$e.e(j2);
    }

    public final long c(od1 od1Var) {
        while (od1Var.j() < od1Var.c() - 6 && !hq1.i(od1Var, this.a, this.b, this.c)) {
            od1Var.k(1);
        }
        if (od1Var.j() < od1Var.c() - 6) {
            return this.c.a;
        }
        od1Var.k((int) (od1Var.c() - od1Var.j()));
        return this.a.j;
    }

    public /* synthetic */ eq1$b(lq1 lq1Var, int i, eq1$a eq1_a) {
        this(lq1Var, i);
    }
}
