package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class y82 implements xd4 {
    public final yo2 a;
    public final yo2 b;
    public long c;

    public y82(long[] jArr, long[] jArr2, long j) {
        yo2 yo2Var;
        yo2 yo2Var2;
        fw3.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            yo2Var = new yo2(length);
            this.a = yo2Var;
            yo2Var2 = new yo2(length);
            this.b = yo2Var2;
        } else {
            int i = length + 1;
            yo2Var = new yo2(i);
            this.a = yo2Var;
            yo2Var2 = new yo2(i);
            this.b = yo2Var2;
            yo2Var.a(0L);
            yo2Var2.a(0L);
        }
        yo2Var.b(jArr);
        yo2Var2.b(jArr2);
        this.c = j;
    }

    @Override // defpackage.xd4
    public xd4$a c(long j) {
        if (this.b.d() == 0) {
            return new xd4$a(zd4.c);
        }
        int iE = f85.e(this.b, j, true, true);
        zd4 zd4Var = new zd4(this.b.c(iE), this.a.c(iE));
        if (zd4Var.a == j || iE == this.b.d() - 1) {
            return new xd4$a(zd4Var);
        }
        int i = iE + 1;
        return new xd4$a(zd4Var, new zd4(this.b.c(i), this.a.c(i)));
    }

    @Override // defpackage.xd4
    public boolean e() {
        return this.b.d() > 0;
    }

    public long f(long j) {
        if (this.b.d() == 0) {
            return -9223372036854775807L;
        }
        return this.b.c(f85.e(this.a, j, true, true));
    }

    @Override // defpackage.xd4
    public long h() {
        return this.c;
    }

    public void i(long j, long j2) {
        if (this.b.d() == 0 && j > 0) {
            this.a.a(0L);
            this.b.a(0L);
        }
        this.a.a(j2);
        this.b.a(j);
    }

    public boolean j(long j, long j2) {
        if (this.b.d() == 0) {
            return false;
        }
        yo2 yo2Var = this.b;
        return j - yo2Var.c(yo2Var.d() - 1) < j2;
    }

    public void k(long j) {
        this.c = j;
    }
}
