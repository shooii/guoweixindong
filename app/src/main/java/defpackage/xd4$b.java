package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xd4$b implements xd4 {
    public final long a;
    public final xd4$a b;

    public xd4$b(long j, long j2) {
        this.a = j;
        this.b = new xd4$a(j2 == 0 ? zd4.c : new zd4(0L, j2));
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return this.b;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return false;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.a;
    }

    public xd4$b(long j) {
        this(j, 0L);
    }
}
