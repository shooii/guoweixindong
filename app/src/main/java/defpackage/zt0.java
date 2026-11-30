package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zt0 implements al3 {
    public final zk3 a;
    public final long b;
    public final long c;
    public final fn4 d;
    public int e;
    public long f;
    public long g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    public zt0(fn4 fn4Var, long j, long j2, long j3, long j4, boolean z) {
        fw3.d(j >= 0 && j2 > j);
        this.d = fn4Var;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.f = j4;
            this.e = 4;
        } else {
            this.e = 0;
        }
        this.a = new zk3();
    }

    public static /* synthetic */ fn4 d(zt0 zt0Var) {
        return zt0Var.d;
    }

    public static /* synthetic */ long e(zt0 zt0Var) {
        return zt0Var.b;
    }

    public static /* synthetic */ long f(zt0 zt0Var) {
        return zt0Var.f;
    }

    public static /* synthetic */ long g(zt0 zt0Var) {
        return zt0Var.c;
    }

    @Override // defpackage.al3
    public long a(od1 od1Var) throws rp3 {
        int i = this.e;
        if (i == 0) {
            long position = od1Var.getPosition();
            this.g = position;
            this.e = 1;
            long j = this.c - 65307;
            if (j > position) {
                return j;
            }
        } else if (i != 1) {
            if (i == 2) {
                long jI = i(od1Var);
                if (jI != -1) {
                    return jI;
                }
                this.e = 3;
            } else if (i != 3) {
                if (i == 4) {
                    return -1L;
                }
                mq5.a();
                return 0L;
            }
            k(od1Var);
            this.e = 4;
            return -(this.k + 2);
        }
        this.f = j(od1Var);
        this.e = 4;
        return this.g;
    }

    @Override // defpackage.al3
    public /* bridge */ /* synthetic */ xd4 b() {
        return h();
    }

    @Override // defpackage.al3
    public void c(long j) {
        this.h = f85.o(j, 0L, this.f - 1);
        this.e = 2;
        this.i = this.b;
        this.j = this.c;
        this.k = 0L;
        this.l = this.f;
    }

    public zt0$b h() {
        if (this.f != 0) {
            return new zt0$b(this, null);
        }
        return null;
    }

    public final long i(od1 od1Var) throws rp3 {
        if (this.i == this.j) {
            return -1L;
        }
        long position = od1Var.getPosition();
        if (!this.a.d(od1Var, this.j)) {
            long j = this.i;
            if (j != position) {
                return j;
            }
            sk5.a("No ogg page can be found.");
            return 0L;
        }
        this.a.a(od1Var, false);
        od1Var.g();
        long j2 = this.h;
        zk3 zk3Var = this.a;
        long j3 = zk3Var.c;
        long j4 = j2 - j3;
        int i = zk3Var.h + zk3Var.i;
        if (0 <= j4 && j4 < 72000) {
            return -1L;
        }
        if (j4 < 0) {
            this.j = position;
            this.l = j3;
        } else {
            this.i = od1Var.getPosition() + ((long) i);
            this.k = this.a.c;
        }
        long j5 = this.j;
        long j6 = this.i;
        if (j5 - j6 < 100000) {
            this.j = j6;
            return j6;
        }
        long position2 = od1Var.getPosition() - (((long) i) * (j4 <= 0 ? 2L : 1L));
        long j7 = this.j;
        long j8 = this.i;
        return f85.o(position2 + ((j4 * (j7 - j8)) / (this.l - this.k)), j8, j7 - 1);
    }

    public long j(od1 od1Var) throws rp3, EOFException {
        this.a.b();
        if (!this.a.c(od1Var)) {
            xk5.a();
            return 0L;
        }
        this.a.a(od1Var, false);
        zk3 zk3Var = this.a;
        od1Var.m(zk3Var.h + zk3Var.i);
        long j = this.a.c;
        while (true) {
            zk3 zk3Var2 = this.a;
            if ((zk3Var2.b & 4) == 4 || !zk3Var2.c(od1Var) || od1Var.getPosition() >= this.c || !this.a.a(od1Var, true)) {
                break;
            }
            zk3 zk3Var3 = this.a;
            if (!qd1.f(od1Var, zk3Var3.h + zk3Var3.i)) {
                break;
            }
            j = this.a.c;
        }
        return j;
    }

    public final void k(od1 od1Var) throws rp3 {
        while (true) {
            this.a.c(od1Var);
            this.a.a(od1Var, false);
            zk3 zk3Var = this.a;
            if (zk3Var.c > this.h) {
                od1Var.g();
                return;
            } else {
                od1Var.m(zk3Var.h + zk3Var.i);
                this.i = od1Var.getPosition();
                this.k = this.a.c;
            }
        }
    }
}
