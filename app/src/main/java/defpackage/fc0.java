package defpackage;

import androidx.media3.exoplayer.k;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fc0 implements vu2, vu2$a {
    public final vu2 a;
    public vu2$a b;
    public fc0$a[] c = new fc0$a[0];
    public long d;
    public long e;
    public long f;
    public long g;
    public gc0 h;

    public fc0(vu2 vu2Var, boolean z, long j, long j2) {
        this.a = vu2Var;
        this.d = z ? j : -9223372036854775807L;
        this.e = -9223372036854775807L;
        this.f = j;
        this.g = j2;
    }

    public static long k(long j, long j2, long j3) {
        long jMax = Math.max(j, j2);
        return j3 != Long.MIN_VALUE ? Math.min(jMax, j3) : jMax;
    }

    public static boolean q(long j, long j2, xc1[] xc1VarArr) {
        if (j < j2) {
            return true;
        }
        if (j != 0) {
            for (xc1 xc1Var : xc1VarArr) {
                if (xc1Var != null) {
                    zr1 zr1VarK = xc1Var.k();
                    if (!vz2.a(zr1VarK.o, zr1VarK.k)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final yd4 a(long j, yd4 yd4Var) {
        long jO = f85.o(yd4Var.a, 0L, j - this.f);
        long j2 = yd4Var.b;
        long j3 = this.g;
        long jO2 = f85.o(j2, 0L, j3 == Long.MIN_VALUE ? Long.MAX_VALUE : j3 - j);
        return (jO == yd4Var.a && jO2 == yd4Var.b) ? yd4Var : new yd4(jO, jO2);
    }

    @Override // defpackage.vu2
    public boolean b(k kVar) {
        return this.a.b(kVar);
    }

    @Override // defpackage.vu2
    public long c(xc1[] xc1VarArr, boolean[] zArr, kb4[] kb4VarArr, boolean[] zArr2, long j) {
        this.c = new fc0$a[kb4VarArr.length];
        kb4[] kb4VarArr2 = new kb4[kb4VarArr.length];
        int i = 0;
        while (true) {
            kb4 kb4Var = null;
            if (i >= kb4VarArr.length) {
                break;
            }
            fc0$a[] fc0_aArr = this.c;
            fc0$a fc0_a = (fc0$a) kb4VarArr[i];
            fc0_aArr[i] = fc0_a;
            if (fc0_a != null) {
                kb4Var = fc0_a.a;
            }
            kb4VarArr2[i] = kb4Var;
            i++;
        }
        long jC = this.a.c(xc1VarArr, zArr, kb4VarArr2, zArr2, j);
        long jK = k(jC, j, this.g);
        this.d = (m() && q(jC, j, xc1VarArr)) ? jK : -9223372036854775807L;
        for (int i2 = 0; i2 < kb4VarArr.length; i2++) {
            kb4 kb4Var2 = kb4VarArr2[i2];
            fc0$a[] fc0_aArr2 = this.c;
            if (kb4Var2 == null) {
                fc0_aArr2[i2] = null;
            } else {
                fc0$a fc0_a2 = fc0_aArr2[i2];
                if (fc0_a2 == null || fc0_a2.a != kb4Var2) {
                    fc0_aArr2[i2] = new fc0$a(this, kb4Var2);
                }
            }
            kb4VarArr[i2] = this.c[i2];
        }
        return jK;
    }

    @Override // defpackage.vu2
    public long d() {
        long jD = this.a.d();
        if (jD != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || jD < j) {
                return jD;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.vu2
    public long e(long j, yd4 yd4Var) {
        long j2 = this.f;
        if (j == j2) {
            return j2;
        }
        return this.a.e(j, a(j, yd4Var));
    }

    @Override // defpackage.ke4$a
    public /* bridge */ /* synthetic */ void f(ke4 ke4Var) {
        n((vu2) ke4Var);
    }

    @Override // defpackage.vu2
    public long g(long j) {
        this.d = -9223372036854775807L;
        for (fc0$a fc0_a : this.c) {
            if (fc0_a != null) {
                fc0_a.d();
            }
        }
        return k(this.a.g(j), this.f, this.g);
    }

    @Override // defpackage.vu2
    public boolean h() {
        return this.a.h();
    }

    @Override // defpackage.vu2
    public long i() {
        if (m()) {
            long j = this.d;
            this.d = -9223372036854775807L;
            this.e = j;
            long jI = i();
            return jI != -9223372036854775807L ? jI : j;
        }
        long jI2 = this.a.i();
        if (jI2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long jK = k(jI2, this.f, this.g);
        if (jK == this.e) {
            return -9223372036854775807L;
        }
        this.e = jK;
        return jK;
    }

    @Override // defpackage.vu2$a
    public void j(vu2 vu2Var) {
        if (this.h != null) {
            return;
        }
        ((vu2$a) fw3.n(this.b)).j(this);
    }

    @Override // defpackage.vu2
    public void l() throws gc0 {
        gc0 gc0Var = this.h;
        if (gc0Var != null) {
            throw gc0Var;
        }
        this.a.l();
    }

    public boolean m() {
        return this.d != -9223372036854775807L;
    }

    public void n(vu2 vu2Var) {
        ((vu2$a) fw3.n(this.b)).f(this);
    }

    @Override // defpackage.vu2
    public void o(vu2$a vu2_a, long j) {
        this.b = vu2_a;
        this.a.o(this, j);
    }

    @Override // defpackage.vu2
    public e25 p() {
        return this.a.p();
    }

    @Override // defpackage.vu2
    public long r() {
        long jR = this.a.r();
        if (jR != Long.MIN_VALUE) {
            long j = this.g;
            if (j == Long.MIN_VALUE || jR < j) {
                return jR;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // defpackage.vu2
    public void s(long j, boolean z) {
        this.a.s(j, z);
    }

    public void t(long j, long j2) {
        this.f = j;
        this.g = j2;
    }

    @Override // defpackage.vu2
    public void v(long j) {
        this.a.v(j);
    }
}
