package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o85 implements ae4 {
    public final long[] a;
    public final long[] b;
    public final long c;
    public final long d;
    public final long e;
    public final int f;

    public o85(long[] jArr, long[] jArr2, long j, long j2, long j3, int i) {
        this.a = jArr;
        this.b = jArr2;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
    }

    public static o85 i(long j, long j2, q23$a q23_a, op3 op3Var) {
        int iQ;
        op3Var.g0(6);
        int iZ = op3Var.z();
        long j3 = j2 + ((long) q23_a.c);
        long jMax = ((long) iZ) + j3;
        int iZ2 = op3Var.z();
        if (iZ2 <= 0) {
            return null;
        }
        long jX0 = f85.X0((((long) iZ2) * ((long) q23_a.g)) - 1, q23_a.d);
        int iY = op3Var.Y();
        int iY2 = op3Var.Y();
        int iY3 = op3Var.Y();
        op3Var.g0(2);
        int i = iY2;
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        int i2 = 0;
        long j4 = j2 + ((long) q23_a.c);
        while (i2 < iY) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i2] = (((long) i2) * jX0) / ((long) iY);
            jArr3[i2] = j4;
            if (iY3 == 1) {
                iQ = op3Var.Q();
            } else if (iY3 == 2) {
                iQ = op3Var.Y();
            } else if (iY3 == 3) {
                iQ = op3Var.T();
            } else {
                if (iY3 != 4) {
                    return null;
                }
                iQ = op3Var.U();
            }
            int i3 = i2;
            int i4 = i;
            j4 += ((long) iQ) * ((long) i4);
            i = i4;
            i2 = i3 + 1;
            iY = iY;
            jArr = jArr4;
            jArr2 = jArr3;
        }
        long[] jArr5 = jArr2;
        long[] jArr6 = jArr;
        if (j != -1 && j != jMax) {
            nn2.h("VbriSeeker", "VBRI data size mismatch: " + j + ", " + jMax);
        }
        if (jMax != j4) {
            nn2.h("VbriSeeker", "VBRI bytes and ToC mismatch (using max): " + jMax + ", " + j4 + "\nSeeking will be inaccurate.");
            jMax = Math.max(jMax, j4);
        }
        return new o85(jArr6, jArr5, jX0, j3, jMax, q23_a.f);
    }

    @Override // defpackage.ae4
    public long a() {
        return this.d;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        int iG = f85.g(this.a, j, true, true);
        zd4 zd4Var = new zd4(this.a[iG], this.b[iG]);
        if (zd4Var.a >= j || iG == this.a.length - 1) {
            return new xd4$a(zd4Var);
        }
        int i = iG + 1;
        return new xd4$a(zd4Var, new zd4(this.a[i], this.b[i]));
    }

    @Override // defpackage.ae4
    public long d() {
        return this.e;
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.ae4
    public long f(long j) {
        return this.a[f85.g(this.b, j, true, true)];
    }

    @Override // defpackage.ae4
    public int g() {
        return this.f;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.c;
    }
}
