package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class nl2$a extends i0 {
    @Override // defpackage.js
    public os a(sp3 sp3Var, gs2 gs2Var) {
        is isVarB = gs2Var.b();
        if (sp3Var.d() >= up3.a) {
            return os.c();
        }
        nl2$b nl2_bI = nl2.i(sp3Var.b(), sp3Var.e(), sp3Var.c() + sp3Var.d(), gs2Var.a() != null);
        if (nl2_bI == null) {
            return os.c();
        }
        int i = nl2_bI.b;
        tl2 tl2Var = new tl2(i - sp3Var.c());
        if ((isVarB instanceof nl2) && nl2.j((ml2) isVarB.e(), nl2_bI.a)) {
            return os.d(tl2Var).a(i);
        }
        nl2 nl2Var = new nl2(nl2_bI.a);
        nl2_bI.a.o(true);
        return os.d(nl2Var, tl2Var).a(i);
    }
}
