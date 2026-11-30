package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class vz1$a extends i0 {
    @Override // defpackage.js
    public os a(sp3 sp3Var, gs2 gs2Var) {
        CharSequence charSequenceA;
        if (sp3Var.d() >= up3.a) {
            return os.c();
        }
        CharSequence charSequenceB = sp3Var.b();
        int iE = sp3Var.e();
        vz1 vz1VarI = vz1.i(charSequenceB, iE);
        if (vz1VarI != null) {
            return os.d(vz1VarI).b(charSequenceB.length());
        }
        int iJ = vz1.j(charSequenceB, iE);
        return (iJ <= 0 || (charSequenceA = gs2Var.a()) == null) ? os.c() : os.d(new vz1(iJ, charSequenceA.toString())).b(charSequenceB.length()).e();
    }
}
