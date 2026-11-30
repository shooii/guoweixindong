package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wh5 {
    public final q23$a a;
    public final long b;
    public final long c;
    public final d23 d;
    public final int e;
    public final int f;
    public final long[] g;

    public wh5(q23$a q23_a, long j, long j2, long[] jArr, d23 d23Var, int i, int i2) {
        this.a = new q23$a(q23_a);
        this.b = j;
        this.c = j2;
        this.g = jArr;
        this.d = d23Var;
        this.e = i;
        this.f = i2;
    }

    public static wh5 c(q23$a q23_a, op3 op3Var) {
        long[] jArr;
        int i;
        int i2;
        int iZ = op3Var.z();
        int iU = (iZ & 1) != 0 ? op3Var.U() : -1;
        long jS = (iZ & 2) != 0 ? op3Var.S() : -1L;
        d23 d23VarD = null;
        if ((iZ & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = op3Var.Q();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iZ & 8) != 0) {
            op3Var.g0(4);
        }
        if (op3Var.a() >= 24) {
            op3Var.g0(11);
            d23VarD = d23.d(op3Var.y(), op3Var.Y(), op3Var.Y());
            op3Var.g0(2);
            int iT = op3Var.T();
            i2 = iT & 4095;
            i = (16773120 & iT) >> 12;
        } else {
            i = -1;
            i2 = -1;
        }
        return new wh5(q23_a, iU, jS, jArr, d23VarD, i, i2);
    }

    public long a() {
        long j = this.b;
        if (j == -1 || j == 0) {
            return -9223372036854775807L;
        }
        q23$a q23_a = this.a;
        return f85.X0((j * ((long) q23_a.g)) - 1, q23_a.d);
    }

    public wx2 b() {
        d23 d23Var = this.d;
        if (d23Var != null) {
            return new wx2(d23Var);
        }
        return null;
    }
}
