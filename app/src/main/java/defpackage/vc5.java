package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vc5 implements b50 {
    public final b50 a;
    public final bd5 b;
    public final cd5 c;
    public final c75$c d;

    public vc5(b50 b50Var, c75$c c75_c, jn4$a jn4_a) {
        this.a = b50Var;
        this.d = c75_c;
        this.b = new bd5(b50Var.g(), jn4_a);
        this.c = new cd5(b50Var.l());
    }

    @Override // defpackage.b50
    public gi3 c() {
        return this.a.c();
    }

    @Override // defpackage.c75$c
    public void e(c75 c75Var) {
        wy4.b();
        this.d.e(c75Var);
    }

    @Override // defpackage.c75$c
    public void f(c75 c75Var) {
        wy4.b();
        this.d.f(c75Var);
    }

    @Override // defpackage.b50
    public a40 g() {
        return this.b;
    }

    @Override // defpackage.b50
    public void j(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.b50
    public void k(Collection collection) {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    @Override // defpackage.b50
    public w40 l() {
        return this.c;
    }

    @Override // defpackage.c75$c
    public void n(c75 c75Var) {
        wy4.b();
        this.d.n(c75Var);
    }

    @Override // defpackage.b50
    public boolean p() {
        return false;
    }

    @Override // defpackage.c75$c
    public void r(c75 c75Var) {
        wy4.b();
        this.d.r(c75Var);
    }

    @Override // defpackage.b50
    public yl2 release() {
        throw new UnsupportedOperationException("Operation not supported by VirtualCamera.");
    }

    public void s(int i) {
        this.c.a(i);
    }
}
