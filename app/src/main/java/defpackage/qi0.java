package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qi0 implements xd4 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public qi0(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            this.d = j - j2;
            this.f = k(j, j2, i);
        }
    }

    public static long k(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }

    @Override // defpackage.xd4
    public boolean b() {
        return this.h;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        if (this.d == -1 && !this.g) {
            return new xd4$a(new zd4(0L, this.b));
        }
        long jI = i(j);
        long j2 = j(jI);
        zd4 zd4Var = new zd4(j2, jI);
        if (this.d != -1 && j2 < j) {
            int i = this.c;
            if (((long) i) + jI < this.a) {
                long j3 = jI + ((long) i);
                return new xd4$a(zd4Var, new zd4(j(j3), j3));
            }
        }
        return new xd4$a(zd4Var);
    }

    @Override // defpackage.xd4
    public boolean e() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.f;
    }

    public final long i(long j) {
        long j2 = (j * ((long) this.e)) / 8000000;
        int i = this.c;
        long jMin = (j2 / ((long) i)) * ((long) i);
        long j3 = this.d;
        if (j3 != -1) {
            jMin = Math.min(jMin, j3 - ((long) i));
        }
        return this.b + Math.max(jMin, 0L);
    }

    public long j(long j) {
        return k(j, this.b, this.e);
    }

    public qi0(long j, long j2, int i, int i2, boolean z) {
        this(j, j2, i, i2, z, true);
    }
}
