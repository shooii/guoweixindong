package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ls$a extends i0 {
    @Override // defpackage.js
    public os a(sp3 sp3Var, gs2 gs2Var) {
        int iE = sp3Var.e();
        if (!ls.i(sp3Var, iE)) {
            return os.c();
        }
        int iC = sp3Var.c() + sp3Var.d();
        int i = iC + 1;
        if (up3.i(sp3Var.b(), iE + 1)) {
            i = iC + 2;
        }
        return os.d(new ls()).a(i);
    }
}
