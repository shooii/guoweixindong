package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ni1$a extends i0 {
    @Override // defpackage.js
    public os a(sp3 sp3Var, gs2 gs2Var) {
        int iD = sp3Var.d();
        if (iD >= up3.a) {
            return os.c();
        }
        int iE = sp3Var.e();
        ni1 ni1VarI = ni1.i(sp3Var.b(), iE, iD);
        return ni1VarI != null ? os.d(ni1VarI).b(iE + ni1.j(ni1VarI).p()) : os.c();
    }
}
