package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class e45$a implements jq$f {
    public final pz4 a;
    public final op3 b = new op3();
    public final int c;
    public final int d;

    public e45$a(int i, pz4 pz4Var, int i2) {
        this.c = i;
        this.a = pz4Var;
        this.d = i2;
    }

    @Override // defpackage.jq$f
    public jq$e a(od1 od1Var, long j) {
        long position = od1Var.getPosition();
        int iMin = (int) Math.min(this.d, od1Var.c() - position);
        this.b.b0(iMin);
        od1Var.o(this.b.f(), 0, iMin);
        return c(this.b, j, position);
    }

    @Override // defpackage.jq$f
    public void b() {
        this.b.c0(f85.f);
    }

    public final jq$e c(op3 op3Var, long j, long j2) {
        int iA;
        int iA2;
        int iJ = op3Var.j();
        long j3 = -1;
        long j4 = -1;
        long j5 = -9223372036854775807L;
        while (op3Var.a() >= 188 && (iA2 = (iA = j45.a(op3Var.f(), op3Var.g(), iJ)) + 188) <= iJ) {
            long jC = j45.c(op3Var, iA, this.c);
            if (jC != -9223372036854775807L) {
                long jB = this.a.b(jC);
                if (jB > j) {
                    return j5 == -9223372036854775807L ? jq$e.d(jB, j2) : jq$e.e(j2 + j4);
                }
                if (100000 + jB > j) {
                    return jq$e.e(((long) iA) + j2);
                }
                j4 = iA;
                j5 = jB;
            }
            op3Var.f0(iA2);
            j3 = iA2;
        }
        return j5 != -9223372036854775807L ? jq$e.f(j5, j2 + j3) : jq$e.d;
    }
}
