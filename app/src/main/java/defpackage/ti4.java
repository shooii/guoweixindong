package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ti4 implements xd4 {
    public final long a;
    public final long b;

    public ti4(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return new xd4$a(new zd4(j, this.b));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.a;
    }

    public ti4(long j) {
        this(j, 0L);
    }
}
