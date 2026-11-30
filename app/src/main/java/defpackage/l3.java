package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l3 implements b50 {
    public final b50 a;
    public final k3 b;
    public final j3 c;

    public l3(b50 b50Var, k3 k3Var) {
        this.a = b50Var;
        this.b = k3Var;
        u30 u30VarA = k3Var.a();
        a40 a40VarG = b50Var.g();
        u30VarA.d0(null);
        this.c = new j3(a40VarG, null);
    }

    @Override // defpackage.b50
    public z30 a() {
        return this.c;
    }

    @Override // defpackage.b50
    public v40 b() {
        return this.b;
    }

    @Override // defpackage.b50
    public gi3 c() {
        return this.a.c();
    }

    @Override // defpackage.b50
    public void d(u30 u30Var) {
        this.a.d(u30Var);
    }

    @Override // defpackage.c75$c
    public void e(c75 c75Var) {
        this.a.e(c75Var);
    }

    @Override // defpackage.c75$c
    public void f(c75 c75Var) {
        this.a.f(c75Var);
    }

    @Override // defpackage.b50
    public a40 g() {
        return this.c;
    }

    @Override // defpackage.b50
    public u30 h() {
        return this.a.h();
    }

    @Override // defpackage.b50
    public void i(boolean z) {
        this.a.i(z);
    }

    @Override // defpackage.b50
    public void j(Collection collection) {
        this.a.j(collection);
    }

    @Override // defpackage.b50
    public void k(Collection collection) {
        this.a.k(collection);
    }

    @Override // defpackage.b50
    public w40 l() {
        return this.b;
    }

    @Override // defpackage.b50
    public boolean m() {
        return this.a.m();
    }

    @Override // defpackage.c75$c
    public void n(c75 c75Var) {
        this.a.n(c75Var);
    }

    @Override // defpackage.b50
    public boolean p() {
        return this.a.p();
    }

    @Override // defpackage.b50
    public void q(boolean z) {
        this.a.q(z);
    }

    @Override // defpackage.c75$c
    public void r(c75 c75Var) {
        this.a.r(c75Var);
    }

    @Override // defpackage.b50
    public yl2 release() {
        return this.a.release();
    }
}
