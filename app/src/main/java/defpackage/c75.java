package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.AeFpsRangeQuirk;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class c75 {
    public j75 e;
    public j75 f;
    public Set g;
    public j75 h;
    public nn4 i;
    public j75 j;
    public Rect k;
    public b50 m;
    public b50 n;
    public String o;
    public boolean a = false;
    public final Set b = new HashSet();
    public final Object c = new Object();
    public c75$b d = c75$b.INACTIVE;
    public Matrix l = new Matrix();
    public mf4 p = mf4.b();
    public mf4 q = mf4.b();

    public c75(j75 j75Var) {
        this.f = j75Var;
        this.h = j75Var;
    }

    public Set A(w40 w40Var) {
        return null;
    }

    public abstract Set B();

    public int C() {
        return ((y62) this.h).E(0);
    }

    public abstract j75$b D(bi0 bi0Var);

    public Rect E() {
        return this.k;
    }

    public boolean F(int i) {
        Iterator it = B().iterator();
        while (it.hasNext()) {
            if (jw4.b(i, ((Integer) it.next()).intValue())) {
                return true;
            }
        }
        return false;
    }

    public boolean G() {
        return this.a;
    }

    public boolean H(b50 b50Var) {
        int iQ = q();
        if (iQ == -1 || iQ == 0) {
            return false;
        }
        if (iQ == 1) {
            return true;
        }
        if (iQ == 2) {
            return b50Var.m();
        }
        b75.a("Unknown mirrorMode: ", iQ);
        return false;
    }

    public j75 I(w40 w40Var, j75 j75Var, j75 j75Var2) {
        g33 g33VarH0;
        if (j75Var2 != null) {
            g33VarH0 = g33.i0(j75Var2);
            g33VarH0.j0(gw4.x);
        } else {
            g33VarH0 = g33.h0();
        }
        if (this.f.e(y62.m) || this.f.e(y62.q)) {
            bi0$a bi0_a = y62.u;
            if (g33VarH0.e(bi0_a)) {
                g33VarH0.j0(bi0_a);
            }
        }
        j75 j75Var3 = this.f;
        bi0$a bi0_a2 = y62.u;
        if (j75Var3.e(bi0_a2)) {
            bi0$a bi0_a3 = y62.s;
            if (g33VarH0.e(bi0_a3) && ((n64) this.f.d(bi0_a2)).d() != null) {
                g33VarH0.j0(bi0_a3);
            }
        }
        Iterator it = this.f.c().iterator();
        while (it.hasNext()) {
            bi0.u(g33VarH0, g33VarH0, this.f, (bi0$a) it.next());
        }
        if (j75Var != null) {
            for (bi0$a bi0_a4 : j75Var.c()) {
                if (!bi0_a4.c().equals(gw4.x.c())) {
                    bi0.u(g33VarH0, g33VarH0, j75Var, bi0_a4);
                }
            }
        }
        if (g33VarH0.e(y62.q)) {
            bi0$a bi0_a5 = y62.m;
            if (g33VarH0.e(bi0_a5)) {
                g33VarH0.j0(bi0_a5);
            }
        }
        bi0$a bi0_a6 = y62.u;
        if (g33VarH0.e(bi0_a6) && ((n64) g33VarH0.d(bi0_a6)).a() != 0) {
            g33VarH0.I(j75.H, Boolean.TRUE);
        }
        c(g33VarH0);
        return P(w40Var, D(g33VarH0));
    }

    public final void J() {
        this.d = c75$b.ACTIVE;
        M();
    }

    public final void K() {
        this.d = c75$b.INACTIVE;
        M();
    }

    public final void L() {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            ((c75$c) it.next()).e(this);
        }
    }

    public final void M() {
        int iOrdinal = this.d.ordinal();
        if (iOrdinal == 0) {
            Iterator it = this.b.iterator();
            while (it.hasNext()) {
                ((c75$c) it.next()).f(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = this.b.iterator();
            while (it2.hasNext()) {
                ((c75$c) it2.next()).r(this);
            }
        }
    }

    public abstract j75 P(w40 w40Var, j75$b j75_b);

    public void Q() {
        this.a = true;
    }

    public void R() {
        this.a = false;
    }

    public abstract nn4 S(bi0 bi0Var);

    public abstract nn4 T(nn4 nn4Var, nn4 nn4Var2);

    public final void V(c75$c c75_c) {
        this.b.remove(c75_c);
    }

    public void W(n40 n40Var) {
        hw3.a(true);
    }

    public void X(Set set) {
        this.g = set != null ? new HashSet(set) : null;
    }

    public void Y(Matrix matrix) {
        this.l = new Matrix(matrix);
    }

    public void Z(Rect rect) {
        this.k = rect;
    }

    public final void a(c75$c c75_c) {
        this.b.add(c75_c);
    }

    public final void a0(b50 b50Var) {
        U();
        synchronized (this.c) {
            try {
                b50 b50Var2 = this.m;
                if (b50Var == b50Var2) {
                    V(b50Var2);
                    this.m = null;
                }
                b50 b50Var3 = this.n;
                if (b50Var == b50Var3) {
                    V(b50Var3);
                    this.n = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.i = null;
        this.k = null;
        this.h = this.f;
        this.e = null;
        this.j = null;
    }

    public void b(mf4$b mf4_b, nn4 nn4Var) {
        if (!nn4.a.equals(nn4Var.c())) {
            mf4_b.t(nn4Var.c());
            return;
        }
        synchronized (this.c) {
            try {
                List listC = ((b50) hw3.g(this.m)).l().o().c(AeFpsRangeQuirk.class);
                boolean z = true;
                if (listC.size() > 1) {
                    z = false;
                }
                hw3.b(z, "There should not have more than one AeFpsRangeQuirk.");
                if (!listC.isEmpty()) {
                    mf4_b.t(((AeFpsRangeQuirk) listC.get(0)).a());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b0(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.p = (mf4) list.get(0);
        if (list.size() > 1) {
            this.q = (mf4) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (zw0 zw0Var : ((mf4) it.next()).o()) {
                if (zw0Var.g() == null) {
                    zw0Var.p(getClass());
                }
            }
        }
    }

    public final void c(g33 g33Var) {
        wn2.a("UseCase", "applyFeaturesToConfig: mFeatureGroup = " + this.g + ", this = " + this);
        Set<wy1> set = this.g;
        if (set == null) {
            return;
        }
        l51 l51VarE = n51.j;
        Range range = nn4.a;
        ia5$b ia5_bE = ia5.j;
        for (wy1 wy1Var : set) {
            if (wy1Var instanceof n51) {
                l51VarE = ((n51) wy1Var).e();
            } else if (wy1Var instanceof ss1) {
                ss1 ss1Var = (ss1) wy1Var;
                range = new Range(Integer.valueOf(ss1Var.f()), Integer.valueOf(ss1Var.e()));
            } else if (wy1Var instanceof ia5) {
                ia5_bE = ((ia5) wy1Var).e();
            }
        }
        if ((this instanceof ww3) || q60.d0(this)) {
            g33Var.I(w62.l, l51VarE);
        }
        g33Var.I(j75.F, range);
        int i = c75$a.a[ia5_bE.ordinal()];
        if (i == 1) {
            g33Var.I(j75.K, 1);
            g33Var.I(j75.L, 1);
        } else if (i == 2) {
            g33Var.I(j75.K, 0);
            g33Var.I(j75.L, 2);
        } else {
            if (i != 3) {
                return;
            }
            g33Var.I(j75.K, 2);
            g33Var.I(j75.L, 0);
        }
    }

    public void c0(nn4 nn4Var, nn4 nn4Var2) {
        this.i = T(nn4Var, nn4Var2);
    }

    public final void d(b50 b50Var, b50 b50Var2, j75 j75Var, j75 j75Var2) {
        synchronized (this.c) {
            try {
                this.m = b50Var;
                this.n = b50Var2;
                a(b50Var);
                if (b50Var2 != null) {
                    a(b50Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = j75Var;
        this.j = j75Var2;
        this.h = I(b50Var.l(), this.e, this.j);
        N();
    }

    public void d0(bi0 bi0Var) {
        this.i = S(bi0Var);
    }

    public j75 e() {
        return this.f;
    }

    public int f() {
        return ((y62) this.h).q(-1);
    }

    public nn4 g() {
        return this.i;
    }

    public Size h() {
        nn4 nn4Var = this.i;
        if (nn4Var != null) {
            return nn4Var.f();
        }
        return null;
    }

    public b50 i() {
        b50 b50Var;
        synchronized (this.c) {
            b50Var = this.m;
        }
        return b50Var;
    }

    public a40 j() {
        synchronized (this.c) {
            try {
                b50 b50Var = this.m;
                if (b50Var == null) {
                    return a40.a;
                }
                return b50Var.g();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String k() {
        return ((b50) hw3.h(i(), "No camera attached to use case: " + this)).l().g();
    }

    public j75 l() {
        return this.h;
    }

    public abstract j75 m(boolean z, k75 k75Var);

    public n40 n() {
        return null;
    }

    public Set o() {
        return this.g;
    }

    public int p() {
        return this.h.o();
    }

    public int q() {
        return ((y62) this.h).c0(-1);
    }

    public String r() {
        String strR = this.h.r("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strR);
        return strR;
    }

    public String s() {
        return this.o;
    }

    public int t(b50 b50Var) {
        return u(b50Var, false);
    }

    public int u(b50 b50Var, boolean z) {
        int iU = b50Var.l().u(C());
        return (b50Var.p() || !z) ? iU : t25.u(-iU);
    }

    public b50 v() {
        b50 b50Var;
        synchronized (this.c) {
            b50Var = this.n;
        }
        return b50Var;
    }

    public String w() {
        if (v() == null) {
            return null;
        }
        return v().l().g();
    }

    public mf4 x() {
        return this.q;
    }

    public Matrix y() {
        return this.l;
    }

    public mf4 z() {
        return this.p;
    }

    public void N() {
    }

    public void O() {
    }

    public void U() {
    }
}
