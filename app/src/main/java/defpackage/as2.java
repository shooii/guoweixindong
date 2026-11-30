package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class as2 implements yr2 {
    public final sr2 a;
    public final i54 b;
    public final hk4 c;
    public final Map d;
    public final yr2$a e;

    public as2(sr2 sr2Var, i54 i54Var, hk4 hk4Var, Map map, yr2$a yr2_a) {
        this.a = sr2Var;
        this.b = i54Var;
        this.c = hk4Var;
        this.d = map;
        this.e = yr2_a;
    }

    @Override // defpackage.ed5
    public void A(uj4 uj4Var) {
        F(uj4Var);
    }

    @Override // defpackage.yr2
    public void B() {
        if (this.c.length() <= 0 || '\n' == this.c.h()) {
            return;
        }
        this.c.a('\n');
    }

    @Override // defpackage.ed5
    public void C(a62 a62Var) {
        F(a62Var);
    }

    @Override // defpackage.ed5
    public void D(ks ksVar) {
        F(ksVar);
    }

    public void E(Class cls, int i) {
        ek4 ek4Var = this.a.c().get(cls);
        if (ek4Var != null) {
            b(i, ek4Var.a(this.a, this.b));
        }
    }

    public final void F(b53 b53Var) {
        yr2$c yr2_c = (yr2$c) this.d.get(b53Var.getClass());
        if (yr2_c != null) {
            yr2_c.a(this, b53Var);
        } else {
            s(b53Var);
        }
    }

    @Override // defpackage.yr2
    public void a(b53 b53Var) {
        this.e.b(this, b53Var);
    }

    @Override // defpackage.yr2
    public void b(int i, Object obj) {
        hk4 hk4Var = this.c;
        hk4.j(hk4Var, obj, i, hk4Var.length());
    }

    @Override // defpackage.yr2
    public hk4 builder() {
        return this.c;
    }

    @Override // defpackage.yr2
    public void c(b53 b53Var, int i) {
        E(b53Var.getClass(), i);
    }

    @Override // defpackage.yr2
    public sr2 configuration() {
        return this.a;
    }

    @Override // defpackage.ed5
    public void d(ao3 ao3Var) {
        F(ao3Var);
    }

    @Override // defpackage.ed5
    public void e(uz1 uz1Var) {
        F(uz1Var);
    }

    @Override // defpackage.ed5
    public void f(a42 a42Var) {
        F(a42Var);
    }

    @Override // defpackage.yr2
    public void g(b53 b53Var) {
        this.e.a(this, b53Var);
    }

    @Override // defpackage.ed5
    public void h(fx4 fx4Var) {
        F(fx4Var);
    }

    @Override // defpackage.ed5
    public void i(fp4 fp4Var) {
        F(fp4Var);
    }

    @Override // defpackage.ed5
    public void j(ly4 ly4Var) {
        F(ly4Var);
    }

    @Override // defpackage.ed5
    public void k(mi1 mi1Var) {
        F(mi1Var);
    }

    @Override // defpackage.ed5
    public void l(k71 k71Var) {
        F(k71Var);
    }

    @Override // defpackage.yr2
    public int length() {
        return this.c.length();
    }

    @Override // defpackage.ed5
    public void m(nz1 nz1Var) {
        F(nz1Var);
    }

    @Override // defpackage.ed5
    public void n(ip3 ip3Var) {
        F(ip3Var);
    }

    @Override // defpackage.ed5
    public void o(cl2 cl2Var) {
        F(cl2Var);
    }

    @Override // defpackage.ed5
    public void p(dl2 dl2Var) {
        F(dl2Var);
    }

    @Override // defpackage.ed5
    public void q(sl2 sl2Var) {
        F(sl2Var);
    }

    @Override // defpackage.yr2
    public i54 r() {
        return this.b;
    }

    @Override // defpackage.yr2
    public void s(b53 b53Var) {
        b53 b53VarC = b53Var.c();
        while (b53VarC != null) {
            b53 b53VarE = b53VarC.e();
            b53VarC.a(this);
            b53VarC = b53VarE;
        }
    }

    @Override // defpackage.ed5
    public void t(cu cuVar) {
        F(cuVar);
    }

    @Override // defpackage.ed5
    public void u(c42 c42Var) {
        F(c42Var);
    }

    @Override // defpackage.yr2
    public boolean v(b53 b53Var) {
        return b53Var.e() != null;
    }

    @Override // defpackage.ed5
    public void w(u82 u82Var) {
        F(u82Var);
    }

    @Override // defpackage.ed5
    public void x(s21 s21Var) {
        F(s21Var);
    }

    @Override // defpackage.ed5
    public void y(tc0 tc0Var) {
        F(tc0Var);
    }

    @Override // defpackage.yr2
    public void z() {
        this.c.a('\n');
    }
}
