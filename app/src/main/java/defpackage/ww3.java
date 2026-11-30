package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ww3 extends c75 {
    public ww3$c r;
    public Executor s;
    public mf4$b t;
    public zw0 u;
    public at4 v;
    public wt4 w;
    public lt4 x;
    public mf4$c y;
    public static final ww3$b z = new ww3$b();
    public static final Executor A = b70.c();

    public ww3(yw3 yw3Var) {
        super(yw3Var);
        this.s = A;
    }

    public static /* synthetic */ void e0(ww3 ww3Var, mf4 mf4Var, mf4$g mf4_g) {
        if (ww3Var.i() == null) {
            return;
        }
        ww3Var.p0((yw3) ww3Var.l(), ww3Var.g());
        ww3Var.L();
    }

    public static /* synthetic */ void f0(ww3$c ww3_c, wt4 wt4Var) {
        ww3_c.onSurfaceRequested(wt4Var);
    }

    private void h0() {
        mf4$c mf4_c = this.y;
        if (mf4_c != null) {
            mf4_c.b();
            this.y = null;
        }
        zw0 zw0Var = this.u;
        if (zw0Var != null) {
            zw0Var.d();
            this.u = null;
        }
        lt4 lt4Var = this.x;
        if (lt4Var != null) {
            lt4Var.f();
            this.x = null;
        }
        at4 at4Var = this.v;
        if (at4Var != null) {
            at4Var.i();
            this.v = null;
        }
        wt4 wt4Var = this.w;
        if (wt4Var != null) {
            wt4Var.l();
        }
        this.w = null;
    }

    @Override // defpackage.c75
    public Set B() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.c75
    public j75$b D(bi0 bi0Var) {
        return ww3$a.d(bi0Var);
    }

    @Override // defpackage.c75
    public j75 P(w40 w40Var, j75$b j75_b) {
        j75_b.a().I(w62.j, 34);
        return j75_b.b();
    }

    @Override // defpackage.c75
    public nn4 S(bi0 bi0Var) {
        this.t.g(bi0Var);
        b0(c62.a(this.t.p()));
        return g().i().d(bi0Var).a();
    }

    @Override // defpackage.c75
    public nn4 T(nn4 nn4Var, nn4 nn4Var2) {
        wn2.a("Preview", "onSuggestedStreamSpecUpdated: primaryStreamSpec = " + nn4Var + ", secondaryStreamSpec " + nn4Var2);
        p0((yw3) l(), nn4Var);
        return nn4Var;
    }

    @Override // defpackage.c75
    public void U() {
        h0();
    }

    @Override // defpackage.c75
    public void Z(Rect rect) {
        super.Z(rect);
        l0();
    }

    public final void g0(mf4$b mf4_b, nn4 nn4Var) {
        if (this.r != null) {
            mf4_b.n(this.u, nn4Var.b(), s(), q());
        }
        mf4$c mf4_c = this.y;
        if (mf4_c != null) {
            mf4_c.b();
        }
        mf4$c mf4_c2 = new mf4$c(new vw3(this));
        this.y = mf4_c2;
        mf4_b.s(mf4_c2);
    }

    public final mf4$b i0(yw3 yw3Var, nn4 nn4Var) {
        wy4.b();
        b50 b50VarI = i();
        Objects.requireNonNull(b50VarI);
        b50 b50Var = b50VarI;
        h0();
        hw3.i(this.v == null);
        Matrix matrixY = y();
        boolean zP = b50Var.p();
        Rect rectJ0 = j0(nn4Var.f());
        Objects.requireNonNull(rectJ0);
        this.v = new at4(1, 34, nn4Var, matrixY, zP, rectJ0, u(b50Var, H(b50Var)), f(), o0(b50Var));
        n();
        this.v.e(new tw3(this));
        wt4 wt4VarK = this.v.k(b50Var);
        this.w = wt4VarK;
        this.u = wt4VarK.n();
        if (this.r != null) {
            k0();
        }
        mf4$b mf4_bQ = mf4$b.q(yw3Var, nn4Var.f());
        mf4_bQ.y(nn4Var.g());
        b(mf4_bQ, nn4Var);
        mf4_bQ.x(yw3Var.B());
        if (nn4Var.d() != null) {
            mf4_bQ.g(nn4Var.d());
        }
        g0(mf4_bQ, nn4Var);
        return mf4_bQ;
    }

    public final Rect j0(Size size) {
        if (E() != null) {
            return E();
        }
        if (size != null) {
            return new Rect(0, 0, size.getWidth(), size.getHeight());
        }
        return null;
    }

    public final void k0() {
        l0();
        this.s.execute(new uw3((ww3$c) hw3.g(this.r), (wt4) hw3.g(this.w)));
    }

    public final void l0() {
        b50 b50VarI = i();
        at4 at4Var = this.v;
        if (b50VarI == null || at4Var == null) {
            return;
        }
        at4Var.y(u(b50VarI, H(b50VarI)), f());
    }

    @Override // defpackage.c75
    public j75 m(boolean z2, k75 k75Var) {
        ww3$b ww3_b = z;
        bi0 bi0VarA = k75Var.a(ww3_b.a().S(), 1);
        if (z2) {
            bi0VarA = bi0.Q(bi0VarA, ww3_b.a());
        }
        if (bi0VarA == null) {
            return null;
        }
        return D(bi0VarA).b();
    }

    public void m0(ww3$c ww3_c) {
        n0(A, ww3_c);
    }

    public void n0(Executor executor, ww3$c ww3_c) {
        wy4.b();
        if (ww3_c == null) {
            this.r = null;
            K();
            return;
        }
        this.r = ww3_c;
        this.s = executor;
        if (h() != null) {
            p0((yw3) l(), g());
            L();
        }
        J();
    }

    public final boolean o0(b50 b50Var) {
        return b50Var.p() && H(b50Var);
    }

    public final void p0(yw3 yw3Var, nn4 nn4Var) {
        mf4$b mf4_bI0 = i0(yw3Var, nn4Var);
        this.t = mf4_bI0;
        b0(c62.a(mf4_bI0.p()));
    }

    public String toString() {
        return "Preview:" + r();
    }
}
