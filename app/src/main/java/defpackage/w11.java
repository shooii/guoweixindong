package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class w11 extends qx0 {
    public int m;

    public w11(ug5 ug5Var) {
        super(ug5Var);
        if (ug5Var instanceof x32) {
            this.e = qx0$a.HORIZONTAL_DIMENSION;
        } else {
            this.e = qx0$a.VERTICAL_DIMENSION;
        }
    }

    @Override // defpackage.qx0
    public void d(int i) {
        if (this.j) {
            return;
        }
        this.j = true;
        this.g = i;
        for (mx0 mx0Var : this.k) {
            mx0Var.a(mx0Var);
        }
    }
}
