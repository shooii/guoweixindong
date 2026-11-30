package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mj extends w91 {
    public final long b;
    public final int c;
    public final int d;
    public final long e;
    public final int f;

    public mj(long j, int i, int i2, long j2, int i3) {
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = j2;
        this.f = i3;
    }

    @Override // defpackage.w91
    public int b() {
        return this.d;
    }

    @Override // defpackage.w91
    public long c() {
        return this.e;
    }

    @Override // defpackage.w91
    public int d() {
        return this.c;
    }

    @Override // defpackage.w91
    public int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w91) {
            w91 w91Var = (w91) obj;
            if (this.b == w91Var.f() && this.c == w91Var.d() && this.d == w91Var.b() && this.e == w91Var.c() && this.f == w91Var.e()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.w91
    public long f() {
        return this.b;
    }

    public int hashCode() {
        long j = this.b;
        int i = (((((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.c) * 1000003) ^ this.d) * 1000003;
        long j2 = this.e;
        return this.f ^ ((i ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.b + ", loadBatchSize=" + this.c + ", criticalSectionEnterTimeoutMs=" + this.d + ", eventCleanUpAge=" + this.e + ", maxBlobByteSizePerRow=" + this.f + "}";
    }

    public /* synthetic */ mj(long j, int i, int i2, long j2, int i3, mj$a mj_a) {
        this(j, i, i2, j2, i3);
    }
}
