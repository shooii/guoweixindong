package defpackage;

import java.io.IOException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class th0$a implements jv2, e41 {
    public final Object a;
    public jv2$a b;
    public e41$a c;
    public final /* synthetic */ th0 d;

    public th0$a(th0 th0Var, Object obj) {
        this.d = th0Var;
        this.b = th0Var.t(null);
        this.c = th0Var.r(null);
        this.a = obj;
    }

    @Override // defpackage.e41
    public void D(int i, cv2$b cv2_b, Exception exc) {
        if (a(i, cv2_b)) {
            this.c.l(exc);
        }
    }

    @Override // defpackage.e41
    public void E(int i, cv2$b cv2_b, int i2) {
        if (a(i, cv2_b)) {
            this.c.k(i2);
        }
    }

    @Override // defpackage.jv2
    public void J(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, IOException iOException, boolean z) {
        if (a(i, cv2_b)) {
            this.b.p(om2Var, b(gu2Var, cv2_b), iOException, z);
        }
    }

    @Override // defpackage.e41
    public void K(int i, cv2$b cv2_b) {
        if (a(i, cv2_b)) {
            this.c.j();
        }
    }

    @Override // defpackage.e41
    public void N(int i, cv2$b cv2_b) {
        if (a(i, cv2_b)) {
            this.c.i();
        }
    }

    @Override // defpackage.jv2
    public void V(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var, int i2) {
        if (a(i, cv2_b)) {
            this.b.r(om2Var, b(gu2Var, cv2_b), i2);
        }
    }

    @Override // defpackage.jv2
    public void Y(int i, cv2$b cv2_b, gu2 gu2Var) {
        if (a(i, cv2_b)) {
            this.b.j(b(gu2Var, cv2_b));
        }
    }

    public final boolean a(int i, cv2$b cv2_b) {
        cv2$b cv2_bC;
        if (cv2_b != null) {
            cv2_bC = this.d.C(this.a, cv2_b);
            if (cv2_bC == null) {
                return false;
            }
        } else {
            cv2_bC = null;
        }
        int iE = this.d.E(this.a, i);
        jv2$a jv2_a = this.b;
        if (jv2_a.a != iE || !Objects.equals(jv2_a.b, cv2_bC)) {
            this.b = this.d.s(iE, cv2_bC);
        }
        e41$a e41_a = this.c;
        if (e41_a.a == iE && Objects.equals(e41_a.b, cv2_bC)) {
            return true;
        }
        this.c = this.d.q(iE, cv2_bC);
        return true;
    }

    public final gu2 b(gu2 gu2Var, cv2$b cv2_b) {
        long jD = this.d.D(this.a, gu2Var.f, cv2_b);
        long jD2 = this.d.D(this.a, gu2Var.g, cv2_b);
        return (jD == gu2Var.f && jD2 == gu2Var.g) ? gu2Var : new gu2(gu2Var.a, gu2Var.b, gu2Var.c, gu2Var.d, gu2Var.e, jD, jD2);
    }

    @Override // defpackage.jv2
    public void b0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        if (a(i, cv2_b)) {
            this.b.l(om2Var, b(gu2Var, cv2_b));
        }
    }

    @Override // defpackage.jv2
    public void c0(int i, cv2$b cv2_b, om2 om2Var, gu2 gu2Var) {
        if (a(i, cv2_b)) {
            this.b.n(om2Var, b(gu2Var, cv2_b));
        }
    }

    @Override // defpackage.e41
    public void m0(int i, cv2$b cv2_b) {
        if (a(i, cv2_b)) {
            this.c.m();
        }
    }

    @Override // defpackage.e41
    public void p0(int i, cv2$b cv2_b, ii2 ii2Var) {
        if (a(i, cv2_b)) {
            this.c.h(ii2Var);
        }
    }
}
