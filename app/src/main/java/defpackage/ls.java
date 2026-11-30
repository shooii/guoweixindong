package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ls extends h0 {
    public final ks a = new ks();

    public static /* synthetic */ boolean i(sp3 sp3Var, int i) {
        return k(sp3Var, i);
    }

    public static boolean k(sp3 sp3Var, int i) {
        CharSequence charSequenceB = sp3Var.b();
        return sp3Var.d() < up3.a && i < charSequenceB.length() && charSequenceB.charAt(i) == '>';
    }

    @Override // defpackage.h0, defpackage.is
    public boolean a() {
        return true;
    }

    @Override // defpackage.h0, defpackage.is
    public boolean d(cs csVar) {
        return true;
    }

    @Override // defpackage.is
    public /* bridge */ /* synthetic */ cs e() {
        return j();
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        int iE = sp3Var.e();
        if (!k(sp3Var, iE)) {
            return es.d();
        }
        int iC = sp3Var.c() + sp3Var.d();
        int i = iC + 1;
        if (up3.i(sp3Var.b(), iE + 1)) {
            i = iC + 2;
        }
        return es.a(i);
    }

    public ks j() {
        return this.a;
    }
}
