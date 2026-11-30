package defpackage;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cs2 extends rh5 {
    public final boolean m;
    public final iz4$c n;
    public final iz4$b o;
    public cs2$a p;
    public bs2 q;
    public boolean r;
    public boolean s;
    public boolean t;

    public cs2(cv2 cv2Var, boolean z) {
        super(cv2Var);
        this.m = z && cv2Var.m();
        this.n = new iz4$c();
        this.o = new iz4$b();
        iz4 iz4VarN = cv2Var.n();
        if (iz4VarN == null) {
            this.p = cs2$a.u(cv2Var.d());
        } else {
            this.p = cs2$a.v(iz4VarN, null, null);
            this.t = true;
        }
    }

    @Override // defpackage.th0, defpackage.bo
    public void A() {
        this.s = false;
        this.r = false;
        super.A();
    }

    @Override // defpackage.rh5
    public cv2$b H(cv2$b cv2_b) {
        return cv2_b.a(S(cv2_b.a));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0074  */
    /* JADX WARN: Code duplicated, block: B:32:0x00be  */
    /* JADX WARN: Code duplicated, block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.rh5
    public void N(iz4 iz4Var) {
        long j;
        cv2$b cv2_bA;
        if (this.s) {
            this.p = this.p.t(iz4Var);
            bs2 bs2Var = this.q;
            if (bs2Var != null) {
                V(bs2Var.k());
            }
        } else {
            if (!iz4Var.q()) {
                iz4Var.n(0, this.n);
                long jC = this.n.c();
                Object obj = this.n.a;
                bs2 bs2Var2 = this.q;
                if (bs2Var2 != null) {
                    long jM = bs2Var2.m();
                    this.p.h(this.q.a.a, this.o);
                    long jO = this.o.o() + jM;
                    if (jO != this.p.n(0, this.n).c()) {
                        j = jO;
                    } else {
                        j = jC;
                    }
                } else {
                    j = jC;
                }
                Pair pairJ = iz4Var.j(this.n, this.o, 0, j);
                Object obj2 = pairJ.first;
                long jLongValue = ((Long) pairJ.second).longValue();
                this.p = this.t ? this.p.t(iz4Var) : cs2$a.v(iz4Var, obj, obj2);
                bs2 bs2Var3 = this.q;
                if (bs2Var3 != null && V(jLongValue)) {
                    cv2$b cv2_b = bs2Var3.a;
                    cv2_bA = cv2_b.a(T(cv2_b.a));
                }
                this.t = true;
                this.s = true;
                z(this.p);
                if (cv2_bA != null) {
                    ((bs2) fw3.n(this.q)).a(cv2_bA);
                }
            }
            this.p = this.t ? this.p.t(iz4Var) : cs2$a.v(iz4Var, iz4$c.q, cs2$a.h);
        }
        cv2_bA = null;
        this.t = true;
        this.s = true;
        z(this.p);
        if (cv2_bA != null) {
            ((bs2) fw3.n(this.q)).a(cv2_bA);
        }
    }

    @Override // defpackage.rh5
    public void Q() {
        if (this.m) {
            return;
        }
        this.r = true;
        P();
    }

    public bs2 R(cv2$b cv2_b, c9 c9Var, long j) {
        bs2 bs2Var = new bs2(cv2_b, c9Var, j);
        bs2Var.w(this.k);
        if (this.s) {
            bs2Var.a(cv2_b.a(T(cv2_b.a)));
            return bs2Var;
        }
        this.q = bs2Var;
        if (!this.r) {
            this.r = true;
            P();
        }
        return bs2Var;
    }

    public final Object S(Object obj) {
        return (cs2$a.s(this.p) == null || !cs2$a.s(this.p).equals(obj)) ? obj : cs2$a.h;
    }

    public final Object T(Object obj) {
        return (cs2$a.s(this.p) == null || !obj.equals(cs2$a.h)) ? obj : cs2$a.s(this.p);
    }

    public iz4 U() {
        return this.p;
    }

    public final boolean V(long j) {
        bs2 bs2Var = this.q;
        int iB = this.p.b(bs2Var.a.a);
        if (iB == -1) {
            return false;
        }
        long j2 = this.p.f(iB, this.o).d;
        if (j2 != -9223372036854775807L && j >= j2) {
            j = Math.max(0L, j2 - 1);
        }
        bs2Var.t(j);
        return true;
    }

    @Override // defpackage.cv2
    public void f(eu2 eu2Var) {
        if (this.t) {
            cs2$a cs2_a = this.p;
            this.p = cs2_a.t(jz4.s(cs2_a.e, eu2Var));
        } else {
            this.p = cs2$a.u(eu2Var);
        }
        this.k.f(eu2Var);
    }

    @Override // defpackage.cv2
    public /* bridge */ /* synthetic */ vu2 h(cv2$b cv2_b, c9 c9Var, long j) {
        return R(cv2_b, c9Var, j);
    }

    @Override // defpackage.cv2
    public void p(vu2 vu2Var) {
        ((bs2) vu2Var).u();
        if (vu2Var == this.q) {
            this.q = null;
        }
    }
}
