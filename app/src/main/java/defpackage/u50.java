package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class u50 implements e84 {
    public final d84 d;

    public u50(long j) {
        this.d = new lz4(j, new u50$a(this, j));
    }

    @Override // defpackage.d84
    public long a() {
        return this.d.a();
    }

    @Override // defpackage.d84
    public d84$c b(d84$b d84_b) {
        return this.d.b(d84_b);
    }

    @Override // defpackage.e84
    public d84 c(long j) {
        return new u50(j);
    }
}
