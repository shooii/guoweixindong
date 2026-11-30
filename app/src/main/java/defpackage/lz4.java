package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class lz4 implements d84 {
    public final long d;
    public final d84 e;

    public lz4(long j, d84 d84Var) {
        hw3.b(j >= 0, "Timeout must be non-negative.");
        this.d = j;
        this.e = d84Var;
    }

    @Override // defpackage.d84
    public long a() {
        return this.d;
    }

    @Override // defpackage.d84
    public d84$c b(d84$b d84_b) {
        d84$c d84_cB = this.e.b(d84_b);
        return (a() <= 0 || d84_b.b() < a() - d84_cB.b()) ? d84_cB : d84$c.d;
    }
}
