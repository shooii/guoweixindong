package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tv$a {
    public final long a;
    public final long b;

    public tv$a(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public boolean a(long j, long j2) {
        long j3 = this.b;
        if (j3 == -1) {
            return j >= this.a;
        }
        if (j2 == -1) {
            return false;
        }
        long j4 = this.a;
        return j4 <= j && j + j2 <= j4 + j3;
    }

    public boolean b(long j, long j2) {
        long j3 = this.a;
        if (j3 > j) {
            return j2 == -1 || j + j2 > j3;
        }
        long j4 = this.b;
        return j4 == -1 || j3 + j4 > j;
    }
}
