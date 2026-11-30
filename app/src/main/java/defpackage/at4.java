package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.Surface;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class at4 {
    public final int a;
    public final Matrix b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final nn4 g;
    public int h;
    public int i;
    public wt4 k;
    public at4$a l;
    public boolean j = false;
    public final Set m = new HashSet();
    public boolean n = false;
    public final List o = new ArrayList();

    public at4(int i, int i2, nn4 nn4Var, Matrix matrix, boolean z, Rect rect, int i3, int i4, boolean z2) {
        this.f = i;
        this.a = i2;
        this.g = nn4Var;
        this.b = matrix;
        this.c = z;
        this.d = rect;
        this.i = i3;
        this.h = i4;
        this.e = z2;
        this.l = new at4$a(nn4Var.f(), i2);
    }

    public static /* synthetic */ void a(at4 at4Var) {
        at4Var.getClass();
        b70.c().execute(new vs4(at4Var));
    }

    public static /* synthetic */ void b(at4 at4Var) {
        if (at4Var.n) {
            return;
        }
        at4Var.u();
    }

    public static /* synthetic */ void c(at4 at4Var, int i, int i2) {
        boolean z;
        boolean z2 = true;
        if (at4Var.i != i) {
            at4Var.i = i;
            z = true;
        } else {
            z = false;
        }
        if (at4Var.h != i2) {
            at4Var.h = i2;
        } else {
            z2 = z;
        }
        if (z2) {
            at4Var.w();
        }
    }

    public static /* synthetic */ yl2 d(at4 at4Var, at4$a at4_a, int i, ct4$a ct4_a, ct4$a ct4_a2, Surface surface) {
        at4Var.getClass();
        hw3.g(surface);
        try {
            at4_a.l();
            ft4 ft4Var = new ft4(surface, at4Var.s(), i, at4Var.g.f(), ct4_a, ct4_a2, at4Var.b);
            ft4Var.j().a(new ws4(at4_a), b70.a());
            at4_a.t(ft4Var);
            return vw1.p(ft4Var);
        } catch (zw0$a e) {
            return vw1.n(e);
        }
    }

    public void e(Runnable runnable) {
        wy4.b();
        h();
        this.m.add(runnable);
    }

    public void f(yj0 yj0Var) {
        hw3.g(yj0Var);
        this.o.add(yj0Var);
    }

    public final void g() {
        hw3.j(!this.j, "Consumer can only be linked once.");
        this.j = true;
    }

    public final void h() {
        hw3.j(!this.n, "Edge is already closed.");
    }

    public final void i() {
        wy4.b();
        this.l.d();
        this.n = true;
        this.o.clear();
        this.m.clear();
    }

    public yl2 j(int i, ct4$a ct4_a, ct4$a ct4_a2) {
        wy4.b();
        h();
        g();
        at4$a at4_a = this.l;
        return vw1.y(at4_a.j(), new ts4(this, at4_a, i, ct4_a, ct4_a2), b70.c());
    }

    public wt4 k(b50 b50Var) {
        return l(b50Var, true);
    }

    public wt4 l(b50 b50Var, boolean z) {
        wy4.b();
        h();
        wt4 wt4Var = new wt4(this.g.f(), b50Var, z, this.g.b(), this.g.g(), this.g.c(), new qs4(this));
        try {
            zw0 zw0VarN = wt4Var.n();
            at4$a at4_a = this.l;
            Objects.requireNonNull(at4_a);
            if (at4_a.u(zw0VarN, new rs4(at4_a))) {
                yl2 yl2VarK = at4_a.k();
                Objects.requireNonNull(zw0VarN);
                yl2VarK.a(new ss4(zw0VarN), b70.a());
            }
            this.k = wt4Var;
            w();
            return wt4Var;
        } catch (RuntimeException e) {
            wt4Var.w();
            throw e;
        } catch (zw0$a e2) {
            throw new AssertionError("Surface is somehow already closed", e2);
        }
    }

    public final void m() {
        wy4.b();
        h();
        this.l.d();
    }

    public Rect n() {
        return this.d;
    }

    public zw0 o() {
        wy4.b();
        h();
        g();
        return this.l;
    }

    public int p() {
        return this.i;
    }

    public Matrix q() {
        return this.b;
    }

    public nn4 r() {
        return this.g;
    }

    public int s() {
        return this.f;
    }

    public boolean t() {
        return this.c;
    }

    public void u() {
        wy4.b();
        h();
        if (this.l.s()) {
            return;
        }
        this.j = false;
        this.l.d();
        this.l = new at4$a(this.g.f(), this.a);
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    public boolean v() {
        return this.e;
    }

    public final void w() {
        wy4.b();
        wt4$h wt4_hG = wt4$h.g(this.d, this.i, this.h, t(), this.b, this.e);
        wt4 wt4Var = this.k;
        if (wt4Var != null) {
            wt4Var.v(wt4_hG);
        }
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            ((yj0) it.next()).accept(wt4_hG);
        }
    }

    public void x(zw0 zw0Var) {
        wy4.b();
        h();
        at4$a at4_a = this.l;
        Objects.requireNonNull(at4_a);
        at4_a.u(zw0Var, new rs4(at4_a));
    }

    public void y(int i, int i2) {
        wy4.e(new us4(this, i, i2));
    }
}
