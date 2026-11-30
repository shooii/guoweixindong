package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z82 implements ae4 {
    public final long a;
    public final long b;
    public final int c;
    public final y82 d;

    public z82(long j, long j2, long j3) {
        this.d = new y82(new long[]{j2}, new long[]{0}, j);
        this.a = j2;
        this.b = j3;
        int i = -2147483647;
        if (j == -9223372036854775807L) {
            this.c = -2147483647;
            return;
        }
        long jA1 = f85.a1(j2 - j3, 8L, j, RoundingMode.HALF_UP);
        if (jA1 > 0 && jA1 <= 2147483647L) {
            i = (int) jA1;
        }
        this.c = i;
    }

    @Override // defpackage.ae4
    public long a() {
        return this.a;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return this.d.c(j);
    }

    @Override // defpackage.ae4
    public long d() {
        return this.b;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return this.d.e();
    }

    @Override // defpackage.ae4
    public long f(long j) {
        return this.d.f(j);
    }

    @Override // defpackage.ae4
    public int g() {
        return this.c;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.d.h();
    }

    public boolean i(long j) {
        return this.d.j(j, 100000L);
    }

    public void j(long j, long j2) {
        if (i(j)) {
            return;
        }
        this.d.i(j, j2);
    }

    public void k(long j) {
        this.d.k(j);
    }
}
