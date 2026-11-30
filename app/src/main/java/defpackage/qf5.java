package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qf5 implements xd4 {
    public final of5 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public qf5(of5 of5Var, int i, long j, long j2) {
        this.a = of5Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ((long) of5Var.e);
        this.d = j3;
        this.e = i(j3);
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        long jO = f85.o((((long) this.a.c) * j) / (((long) this.b) * 1000000), 0L, this.d - 1);
        long j2 = this.c + (((long) this.a.e) * jO);
        long jI = i(jO);
        zd4 zd4Var = new zd4(jI, j2);
        if (jI >= j || jO == this.d - 1) {
            return new xd4$a(zd4Var);
        }
        long j3 = jO + 1;
        return new xd4$a(zd4Var, new zd4(i(j3), this.c + (((long) this.a.e) * j3)));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.e;
    }

    public final long i(long j) {
        return f85.Y0(j * ((long) this.b), 1000000L, this.a.c);
    }
}
