package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class tl2 extends h0 {
    public final sl2 a = new sl2();
    public int b;
    public boolean c;

    public tl2(int i) {
        this.b = i;
    }

    @Override // defpackage.h0, defpackage.is
    public boolean a() {
        return true;
    }

    @Override // defpackage.h0, defpackage.is
    public boolean d(cs csVar) {
        if (!this.c) {
            return true;
        }
        cs csVarM = this.a.m();
        if (!(csVarM instanceof ml2)) {
            return true;
        }
        ((ml2) csVarM).o(false);
        return true;
    }

    @Override // defpackage.is
    public cs e() {
        return this.a;
    }

    @Override // defpackage.is
    public es g(sp3 sp3Var) {
        if (!sp3Var.a()) {
            return sp3Var.d() >= this.b ? es.a(sp3Var.c() + this.b) : es.d();
        }
        if (this.a.c() == null) {
            return es.d();
        }
        cs csVarE = sp3Var.f().e();
        this.c = (csVarE instanceof ip3) || (csVarE instanceof sl2);
        return es.b(sp3Var.e());
    }
}
