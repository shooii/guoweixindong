package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kq1 implements xd4 {
    public final lq1 a;
    public final long b;

    public kq1(lq1 lq1Var, long j) {
        this.a = lq1Var;
        this.b = j;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        fw3.n(this.a.k);
        lq1 lq1Var = this.a;
        lq1$a lq1_a = lq1Var.k;
        long[] jArr = lq1_a.a;
        long[] jArr2 = lq1_a.b;
        int iG = f85.g(jArr, lq1Var.i(j), true, false);
        zd4 zd4VarI = i(iG == -1 ? 0L : jArr[iG], iG != -1 ? jArr2[iG] : 0L);
        if (zd4VarI.a == j || iG == jArr.length - 1) {
            return new xd4$a(zd4VarI);
        }
        int i = iG + 1;
        return new xd4$a(zd4VarI, i(jArr[i], jArr2[i]));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.a.f();
    }

    public final zd4 i(long j, long j2) {
        return new zd4((j * 1000000) / ((long) this.a.e), this.b + j2);
    }
}
