package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hl implements fl {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public hl(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static hl b(op3 op3Var) {
        int iD = op3Var.D();
        op3Var.g0(8);
        int iD2 = op3Var.D();
        int iD3 = op3Var.D();
        op3Var.g0(4);
        int iD4 = op3Var.D();
        op3Var.g0(12);
        return new hl(iD, iD2, iD3, iD4);
    }

    public boolean a() {
        return (this.b & 16) == 16;
    }

    @Override // defpackage.fl
    public int getType() {
        return 1751742049;
    }
}
