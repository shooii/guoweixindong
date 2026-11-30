package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f45 {
    public final int a;
    public boolean d;
    public boolean e;
    public boolean f;
    public final pz4 b = new pz4(0);
    public long g = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public long i = -9223372036854775807L;
    public final op3 c = new op3();

    public f45(int i) {
        this.a = i;
    }

    public final int a(od1 od1Var) {
        this.c.c0(f85.f);
        this.d = true;
        od1Var.g();
        return 0;
    }

    public long b() {
        return this.i;
    }

    public pz4 c() {
        return this.b;
    }

    public boolean d() {
        return this.d;
    }

    public int e(od1 od1Var, xv3 xv3Var, int i) {
        if (i <= 0) {
            return a(od1Var);
        }
        if (!this.f) {
            return h(od1Var, xv3Var, i);
        }
        if (this.h == -9223372036854775807L) {
            return a(od1Var);
        }
        if (!this.e) {
            return f(od1Var, xv3Var, i);
        }
        long j = this.g;
        if (j == -9223372036854775807L) {
            return a(od1Var);
        }
        this.i = this.b.c(this.h) - this.b.b(j);
        return a(od1Var);
    }

    public final int f(od1 od1Var, xv3 xv3Var, int i) {
        int iMin = (int) Math.min(this.a, od1Var.c());
        if (od1Var.getPosition() != 0) {
            xv3Var.a = 0L;
            return 1;
        }
        this.c.b0(iMin);
        od1Var.g();
        od1Var.o(this.c.f(), 0, iMin);
        this.g = g(this.c, i);
        this.e = true;
        return 0;
    }

    public final long g(op3 op3Var, int i) {
        int iJ = op3Var.j();
        for (int iG = op3Var.g(); iG < iJ; iG++) {
            if (op3Var.f()[iG] == 71) {
                long jC = j45.c(op3Var, iG, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final int h(od1 od1Var, xv3 xv3Var, int i) {
        long jC = od1Var.c();
        int iMin = (int) Math.min(this.a, jC);
        long j = jC - ((long) iMin);
        if (od1Var.getPosition() != j) {
            xv3Var.a = j;
            return 1;
        }
        this.c.b0(iMin);
        od1Var.g();
        od1Var.o(this.c.f(), 0, iMin);
        this.h = i(this.c, i);
        this.f = true;
        return 0;
    }

    public final long i(op3 op3Var, int i) {
        int iG = op3Var.g();
        int iJ = op3Var.j();
        for (int i2 = iJ - 188; i2 >= iG; i2--) {
            if (j45.b(op3Var.f(), iG, iJ, i2)) {
                long jC = j45.c(op3Var, i2, i);
                if (jC != -9223372036854775807L) {
                    return jC;
                }
            }
        }
        return -9223372036854775807L;
    }
}
