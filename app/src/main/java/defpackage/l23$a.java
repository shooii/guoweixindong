package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l23$a implements xd4 {
    public final long a;
    public final l23$b[] b;
    public final int c;

    public l23$a(long j, l23$b[] l23_bArr, int i) {
        this.a = j;
        this.b = l23_bArr;
        this.c = i;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        return i(j, -1);
    }

    @Override // defpackage.xd4
    public boolean e() {
        return true;
    }

    @Override // defpackage.xd4
    public long h() {
        return this.a;
    }

    public xd4$a i(long j, int i) {
        long j2;
        long jM;
        long j3;
        long j4;
        int iB;
        long j5 = j;
        l23$b[] l23_bArr = this.b;
        if (l23_bArr.length == 0) {
            return new xd4$a(zd4.c);
        }
        int i2 = i != -1 ? i : this.c;
        if (i2 != -1) {
            h25 h25Var = l23_bArr[i2].b;
            int iL = l23.l(h25Var, j5);
            if (iL == -1) {
                return new xd4$a(zd4.c);
            }
            long j6 = h25Var.f[iL];
            j2 = h25Var.c[iL];
            if (j6 >= j5 || iL >= h25Var.b - 1 || (iB = h25Var.b(j5)) == -1 || iB == iL) {
                j4 = -1;
                j3 = -9223372036854775807L;
            } else {
                j3 = h25Var.f[iB];
                j4 = h25Var.c[iB];
            }
            jM = j4;
            j5 = j6;
        } else {
            j2 = Long.MAX_VALUE;
            jM = -1;
            j3 = -9223372036854775807L;
        }
        if (i == -1) {
            int i3 = 0;
            while (true) {
                l23$b[] l23_bArr2 = this.b;
                if (i3 >= l23_bArr2.length) {
                    break;
                }
                if (i3 != this.c) {
                    h25 h25Var2 = l23_bArr2[i3].b;
                    long jM2 = l23.m(h25Var2, j5, j2);
                    if (j3 != -9223372036854775807L) {
                        jM = l23.m(h25Var2, j3, jM);
                    }
                    j2 = jM2;
                }
                i3++;
            }
        }
        zd4 zd4Var = new zd4(j5, j2);
        return j3 == -9223372036854775807L ? new xd4$a(zd4Var) : new xd4$a(zd4Var, new zd4(j3, jM));
    }
}
