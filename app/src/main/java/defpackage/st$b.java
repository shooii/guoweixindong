package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class st$b {
    public final int a;
    public int b;
    public int c;
    public long d;
    public final boolean e;
    public final op3 f;
    public final op3 g;
    public int h;
    public int i;

    public st$b(op3 op3Var, op3 op3Var2, boolean z) throws rp3 {
        this.g = op3Var;
        this.f = op3Var2;
        this.e = z;
        op3Var2.f0(12);
        this.a = op3Var2.U();
        op3Var.f0(12);
        this.i = op3Var.U();
        qd1.a(op3Var.z() == 1, "first_chunk must be 1");
        this.b = -1;
    }

    public boolean a() {
        int i = this.b + 1;
        this.b = i;
        if (i == this.a) {
            return false;
        }
        boolean z = this.e;
        op3 op3Var = this.f;
        this.d = z ? op3Var.X() : op3Var.S();
        if (this.b == this.h) {
            this.c = this.g.U();
            this.g.g0(4);
            int i2 = this.i - 1;
            this.i = i2;
            this.h = i2 > 0 ? this.g.U() - 1 : -1;
        }
        return true;
    }
}
