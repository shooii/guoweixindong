package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xh5 implements ae4 {
    public final long a;
    public final int b;
    public final long c;
    public final int d;
    public final long e;
    public final long f;
    public final long[] g;

    public xh5(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.a = j;
        this.b = i;
        this.c = j2;
        this.d = i2;
        this.e = j3;
        this.g = jArr;
        this.f = j3 != -1 ? j + j3 : -1L;
    }

    public static xh5 i(wh5 wh5Var, long j) {
        long jA = wh5Var.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        q23$a q23_a = wh5Var.a;
        return new xh5(j, q23_a.c, jA, q23_a.f, wh5Var.c, wh5Var.g);
    }

    @Override // defpackage.ae4
    public long a() {
        return this.a + ((long) this.b);
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        if (!e()) {
            return new xd4$a(new zd4(0L, this.a + ((long) this.b)));
        }
        long jO = f85.o(j, 0L, this.c);
        double d = (jO * 100.0d) / this.c;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = (long[]) fw3.n(this.g);
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        return new xd4$a(new zd4(jO, this.a + f85.o(Math.round((d2 / 256.0d) * this.e), this.b, this.e - 1)));
    }

    @Override // defpackage.ae4
    public long d() {
        return this.f;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return this.g != null;
    }

    @Override // defpackage.ae4
    public long f(long j) {
        long j2 = j - this.a;
        if (!e() || j2 <= this.b) {
            return 0L;
        }
        long[] jArr = (long[]) fw3.n(this.g);
        double d = (j2 * 256.0d) / this.e;
        int iG = f85.g(jArr, (long) d, true, true);
        long j3 = j(iG);
        long j4 = jArr[iG];
        int i = iG + 1;
        long j5 = j(i);
        long j6 = iG == 99 ? 256L : jArr[i];
        return j3 + Math.round((j4 == j6 ? 0.0d : (d - j4) / (j6 - j4)) * (j5 - j3));
    }

    @Override // defpackage.ae4
    public int g() {
        return this.d;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.c;
    }

    public final long j(int i) {
        return (this.c * ((long) i)) / 100;
    }
}
