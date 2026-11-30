package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jz3$b implements jq$f {
    public final pz4 a;
    public final op3 b;

    public jz3$b(pz4 pz4Var) {
        this.a = pz4Var;
        this.b = new op3();
    }

    public static void d(op3 op3Var) {
        int iJ;
        int iJ2 = op3Var.j();
        if (op3Var.a() < 10) {
            op3Var.f0(iJ2);
            return;
        }
        op3Var.g0(9);
        int iQ = op3Var.Q() & 7;
        if (op3Var.a() < iQ) {
            op3Var.f0(iJ2);
            return;
        }
        op3Var.g0(iQ);
        if (op3Var.a() < 4) {
            op3Var.f0(iJ2);
            return;
        }
        if (jz3.j(op3Var.f(), op3Var.g()) == 443) {
            op3Var.g0(4);
            int iY = op3Var.Y();
            if (op3Var.a() < iY) {
                op3Var.f0(iJ2);
                return;
            }
            op3Var.g0(iY);
        }
        while (op3Var.a() >= 4 && (iJ = jz3.j(op3Var.f(), op3Var.g())) != 442 && iJ != 441 && (iJ >>> 8) == 1) {
            op3Var.g0(4);
            if (op3Var.a() < 2) {
                op3Var.f0(iJ2);
                return;
            }
            op3Var.f0(Math.min(op3Var.j(), op3Var.g() + op3Var.Y()));
        }
    }

    @Override // defpackage.jq$f
    public jq$e a(od1 od1Var, long j) {
        long position = od1Var.getPosition();
        int iMin = (int) Math.min(20000L, od1Var.c() - position);
        this.b.b0(iMin);
        od1Var.o(this.b.f(), 0, iMin);
        return c(this.b, j, position);
    }

    @Override // defpackage.jq$f
    public void b() {
        this.b.c0(f85.f);
    }

    public final jq$e c(op3 op3Var, long j, long j2) {
        int iG = -1;
        int iG2 = -1;
        long j3 = -9223372036854775807L;
        while (op3Var.a() >= 4) {
            if (jz3.j(op3Var.f(), op3Var.g()) != 442) {
                op3Var.g0(1);
            } else {
                op3Var.g0(4);
                long jL = kz3.l(op3Var);
                if (jL != -9223372036854775807L) {
                    long jB = this.a.b(jL);
                    if (jB > j) {
                        return j3 == -9223372036854775807L ? jq$e.d(jB, j2) : jq$e.e(j2 + ((long) iG2));
                    }
                    if (100000 + jB > j) {
                        return jq$e.e(j2 + ((long) op3Var.g()));
                    }
                    iG2 = op3Var.g();
                    j3 = jB;
                }
                d(op3Var);
                iG = op3Var.g();
            }
        }
        return j3 != -9223372036854775807L ? jq$e.f(j3, j2 + ((long) iG)) : jq$e.d;
    }

    public /* synthetic */ jz3$b(pz4 pz4Var, jz3$a jz3_a) {
        this(pz4Var);
    }
}
