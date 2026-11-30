package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jm4 implements pd1 {
    public final long a;
    public final pd1 b;

    public jm4(long j, pd1 pd1Var) {
        this.a = j;
        this.b = pd1Var;
    }

    public static /* synthetic */ long a(jm4 jm4Var) {
        return jm4Var.a;
    }

    @Override // defpackage.pd1
    public void j(xd4 xd4Var) {
        this.b.j(new jm4$a(this, xd4Var, xd4Var));
    }

    @Override // defpackage.pd1
    public void m() {
        this.b.m();
    }

    @Override // defpackage.pd1
    public g25 q(int i, int i2) {
        return this.b.q(i, i2);
    }
}
