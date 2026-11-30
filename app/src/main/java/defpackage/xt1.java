package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.g;
import androidx.lifecycle.g$b;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$f0;
import androidx.recyclerview.widget.RecyclerView$h;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xt1 extends RecyclerView$h implements qm4 {
    public final g d;
    public final qt1 e;
    public final hp2 f;
    public final hp2 g;
    public final hp2 h;
    public xt1$g i;
    public boolean j;
    public boolean k;

    public xt1(qt1 qt1Var, g gVar) {
        this.f = new hp2();
        this.g = new hp2();
        this.h = new hp2();
        this.j = false;
        this.k = false;
        this.e = qt1Var;
        this.d = gVar;
        super.x(true);
    }

    public static String C(String str, long j) {
        return str + j;
    }

    public static boolean G(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    public static long N(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    public boolean A(long j) {
        return j >= 0 && j < ((long) g());
    }

    public abstract ws1 B(int i);

    public final void D(int i) {
        long jH = h(i);
        if (this.f.c(jH)) {
            return;
        }
        ws1 ws1VarB = B(i);
        ws1VarB.E1((ws1$n) this.g.d(jH));
        this.f.h(jH, ws1VarB);
    }

    public void E() {
        if (!this.k || S()) {
            return;
        }
        ud udVar = new ud();
        for (int i = 0; i < this.f.k(); i++) {
            long jG = this.f.g(i);
            if (!A(jG)) {
                udVar.add(Long.valueOf(jG));
                this.h.i(jG);
            }
        }
        if (!this.j) {
            this.k = false;
            for (int i2 = 0; i2 < this.f.k(); i2++) {
                long jG2 = this.f.g(i2);
                if (!F(jG2)) {
                    udVar.add(Long.valueOf(jG2));
                }
            }
        }
        Iterator it = udVar.iterator();
        while (it.hasNext()) {
            P(((Long) it.next()).longValue());
        }
    }

    public final boolean F(long j) {
        View viewY;
        if (this.h.c(j)) {
            return true;
        }
        ws1 ws1Var = (ws1) this.f.d(j);
        return (ws1Var == null || (viewY = ws1Var.Y()) == null || viewY.getParent() == null) ? false : true;
    }

    public final Long H(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.h.k(); i2++) {
            if (((Integer) this.h.l(i2)).intValue() == i) {
                if (lValueOf != null) {
                    uk5.a("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                    return null;
                }
                lValueOf = Long.valueOf(this.h.g(i2));
            }
        }
        return lValueOf;
    }

    public final void I(iu1 iu1Var, int i) {
        long jL = iu1Var.l();
        int id = iu1Var.O().getId();
        Long lH = H(id);
        if (lH != null && lH.longValue() != jL) {
            P(lH.longValue());
            this.h.i(lH.longValue());
        }
        this.h.h(jL, Integer.valueOf(id));
        D(i);
        FrameLayout frameLayoutO = iu1Var.O();
        if (va5.N(frameLayoutO)) {
            if (frameLayoutO.getParent() != null) {
                uk5.a("Design assumption violated.");
                return;
            }
            frameLayoutO.addOnLayoutChangeListener(new xt1$a(this, frameLayoutO, iu1Var));
        }
        E();
    }

    public final iu1 J(ViewGroup viewGroup, int i) {
        return iu1.N(viewGroup);
    }

    public final boolean K(iu1 iu1Var) {
        return true;
    }

    public final void L(iu1 iu1Var) {
        O(iu1Var);
        E();
    }

    public final void M(iu1 iu1Var) {
        Long lH = H(iu1Var.O().getId());
        if (lH != null) {
            P(lH.longValue());
            this.h.i(lH.longValue());
        }
    }

    public void O(iu1 iu1Var) {
        ws1 ws1Var = (ws1) this.f.d(iu1Var.l());
        if (ws1Var == null) {
            uk5.a("Design assumption violated.");
            return;
        }
        FrameLayout frameLayoutO = iu1Var.O();
        View viewY = ws1Var.Y();
        if (!ws1Var.e0() && viewY != null) {
            uk5.a("Design assumption violated.");
            return;
        }
        if (ws1Var.e0() && viewY == null) {
            R(ws1Var, frameLayoutO);
            return;
        }
        if (ws1Var.e0() && viewY.getParent() != null) {
            if (viewY.getParent() != frameLayoutO) {
                z(viewY, frameLayoutO);
            }
        } else {
            if (ws1Var.e0()) {
                z(viewY, frameLayoutO);
                return;
            }
            if (S()) {
                if (this.e.F0()) {
                    return;
                }
                this.d.a(new xt1$b(this, iu1Var));
            } else {
                R(ws1Var, frameLayoutO);
                this.e.m().d(ws1Var, "f" + iu1Var.l()).q(ws1Var, g$b.STARTED).i();
                this.i.d(false);
            }
        }
    }

    public final void P(long j) {
        ViewParent parent;
        ws1 ws1Var = (ws1) this.f.d(j);
        if (ws1Var == null) {
            return;
        }
        if (ws1Var.Y() != null && (parent = ws1Var.Y().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!A(j)) {
            this.g.i(j);
        }
        if (!ws1Var.e0()) {
            this.f.i(j);
            return;
        }
        if (S()) {
            this.k = true;
            return;
        }
        if (ws1Var.e0() && A(j)) {
            this.g.h(j, this.e.g1(ws1Var));
        }
        this.e.m().o(ws1Var).i();
        this.f.i(j);
    }

    public final void Q() {
        Handler handler = new Handler(Looper.getMainLooper());
        xt1$d xt1_d = new xt1$d(this);
        this.d.a(new xt1$e(this, handler, xt1_d));
        handler.postDelayed(xt1_d, 10000L);
    }

    public final void R(ws1 ws1Var, FrameLayout frameLayout) {
        this.e.Z0(new xt1$c(this, ws1Var, frameLayout), false);
    }

    public boolean S() {
        return this.e.N0();
    }

    @Override // defpackage.qm4
    public final Parcelable a() {
        Bundle bundle = new Bundle(this.f.k() + this.g.k());
        for (int i = 0; i < this.f.k(); i++) {
            long jG = this.f.g(i);
            ws1 ws1Var = (ws1) this.f.d(jG);
            if (ws1Var != null && ws1Var.e0()) {
                this.e.Y0(bundle, C("f#", jG), ws1Var);
            }
        }
        for (int i2 = 0; i2 < this.g.k(); i2++) {
            long jG2 = this.g.g(i2);
            if (A(jG2)) {
                bundle.putParcelable(C("s#", jG2), (Parcelable) this.g.d(jG2));
            }
        }
        return bundle;
    }

    @Override // defpackage.qm4
    public final void b(Parcelable parcelable) {
        if (!this.g.f() || !this.f.f()) {
            uk5.a("Expected the adapter to be 'fresh' while restoring state.");
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (G(str, "f#")) {
                this.f.h(N(str, "f#"), this.e.p0(bundle, str));
            } else {
                if (!G(str, "s#")) {
                    b.a("Unexpected key in savedState: ", str);
                    return;
                }
                long jN = N(str, "s#");
                ws1$n ws1_n = (ws1$n) bundle.getParcelable(str);
                if (A(jN)) {
                    this.g.h(jN, ws1_n);
                }
            }
        }
        if (this.f.f()) {
            return;
        }
        this.k = true;
        this.j = true;
        E();
        Q();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public long h(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public void n(RecyclerView recyclerView) {
        hw3.a(this.i == null);
        xt1$g xt1_g = new xt1$g(this);
        this.i = xt1_g;
        xt1_g.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void o(RecyclerView$f0 recyclerView$f0, int i) {
        I((iu1) recyclerView$f0, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ RecyclerView$f0 q(ViewGroup viewGroup, int i) {
        return J(viewGroup, i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public void r(RecyclerView recyclerView) {
        this.i.c(recyclerView);
        this.i = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ boolean s(RecyclerView$f0 recyclerView$f0) {
        return K((iu1) recyclerView$f0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void t(RecyclerView$f0 recyclerView$f0) {
        L((iu1) recyclerView$f0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$h
    public /* bridge */ /* synthetic */ void v(RecyclerView$f0 recyclerView$f0) {
        M((iu1) recyclerView$f0);
    }

    public void z(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            uk5.a("Design assumption violated.");
            return;
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    public xt1(bt1 bt1Var) {
        this(bt1Var.c0(), bt1Var.getLifecycle());
    }
}
