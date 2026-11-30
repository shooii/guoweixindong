package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c03 implements ae4 {
    public final long[] a;
    public final long[] b;
    public final long c;

    public c03(long[] jArr, long[] jArr2, long j) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j == -9223372036854775807L ? f85.O0(jArr2[jArr2.length - 1]) : j;
    }

    public static c03 i(long j, b03 b03Var, long j2) {
        int length = b03Var.e.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += (long) (b03Var.c + b03Var.e[i3]);
            j3 += (long) (b03Var.d + b03Var.f[i3]);
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new c03(jArr, jArr2, j2);
    }

    public static Pair j(long j, long[] jArr, long[] jArr2) {
        int iG = f85.g(jArr, j, true, true);
        long j2 = jArr[iG];
        long j3 = jArr2[iG];
        int i = iG + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        long j4 = jArr[i];
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((j4 == j2 ? 0.0d : (j - j2) / (j4 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // defpackage.ae4
    public long a() {
        return 0L;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        Pair pairJ = j(f85.r1(f85.o(j, 0L, this.c)), this.b, this.a);
        return new xd4$a(new zd4(f85.O0(((Long) pairJ.first).longValue()), ((Long) pairJ.second).longValue()));
    }

    @Override // defpackage.ae4
    public long d() {
        return -1L;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.ae4
    public long f(long j) {
        return f85.O0(((Long) j(j, this.a, this.b).second).longValue());
    }

    @Override // defpackage.ae4
    public int g() {
        return -2147483647;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.c;
    }
}
