package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jq1$a implements al3 {
    public lq1 a;
    public lq1$a b;
    public long c = -1;
    public long d = -1;

    public jq1$a(lq1 lq1Var, lq1$a lq1_a) {
        this.a = lq1Var;
        this.b = lq1_a;
    }

    @Override // defpackage.al3
    public long a(od1 od1Var) {
        long j = this.d;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.d = -1L;
        return j2;
    }

    @Override // defpackage.al3
    public xd4 b() {
        fw3.s(this.c != -1);
        return new kq1(this.a, this.c);
    }

    @Override // defpackage.al3
    public void c(long j) {
        long[] jArr = this.b.a;
        this.d = jArr[f85.g(jArr, j, true, true)];
    }

    public void d(long j) {
        this.c = j;
    }
}
