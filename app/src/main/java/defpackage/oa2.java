package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class oa2 implements vv1 {
    public final x94 a;

    public oa2(x94 x94Var) {
        this.a = x94Var;
    }

    public mc4 a(z94 z94Var) {
        u94 u94VarA = this.a.a(z94Var.b().getAddress());
        int iC = z94Var.c();
        long jF = z94Var.f();
        dc4 dc4VarD = z94Var.d();
        z94Var.e();
        return new mc4(u94VarA, iC, jF, dc4VarD, null, z94Var.g(), z94Var.a());
    }

    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((z94) obj);
    }
}
