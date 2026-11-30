package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ri0 extends qi0 implements ae4 {
    public final long i;
    public final int j;
    public final int k;
    public final boolean l;
    public final long m;

    public ri0(long j, long j2, int i, int i2, boolean z, boolean z2) {
        super(j, j2, i, i2, z, z2);
        this.i = j2;
        this.j = i;
        this.k = i2;
        this.l = z;
        this.m = j == -1 ? -1L : j;
    }

    @Override // defpackage.ae4
    public long a() {
        return this.i;
    }

    @Override // defpackage.ae4
    public long d() {
        return this.m;
    }

    @Override // defpackage.ae4
    public long f(long j) {
        return j(j);
    }

    @Override // defpackage.ae4
    public int g() {
        return this.j;
    }

    public ri0 l(long j) {
        return new ri0(j, this.i, this.j, this.k, this.l, false);
    }

    public ri0(long j, long j2, int i, int i2, boolean z) {
        this(j, j2, i, i2, z, true);
    }

    public ri0(long j, long j2, q23$a q23_a, boolean z) {
        this(j, j2, q23_a.f, q23_a.c, z, true);
    }
}
