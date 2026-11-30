package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import defpackage.e44;
import defpackage.h44;
import defpackage.pv3;
import defpackage.va5;
import defpackage.x1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class RecyclerView$w {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public RecyclerView$v g;
    public final /* synthetic */ RecyclerView h;

    public RecyclerView$w(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public void A() {
        for (int i = 0; i < this.c.size(); i++) {
            pv3.a(((RecyclerView$f0) this.c.get(i)).a);
        }
        B(this.h.m);
    }

    public final void B(RecyclerView$h recyclerView$h) {
        C(recyclerView$h, false);
    }

    public final void C(RecyclerView$h recyclerView$h, boolean z) {
        RecyclerView$v recyclerView$v = this.g;
        if (recyclerView$v != null) {
            recyclerView$v.e(recyclerView$h, z);
        }
    }

    public void D(View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        recyclerView$f0J0.n = null;
        recyclerView$f0J0.o = false;
        recyclerView$f0J0.e();
        H(recyclerView$f0J0);
    }

    public void E() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            F(size);
        }
        this.c.clear();
        if (RecyclerView.I0) {
            this.h.j0.b();
        }
    }

    public void F(int i) {
        a((RecyclerView$f0) this.c.get(i), true);
        this.c.remove(i);
    }

    public void G(View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0.y()) {
            this.h.removeDetachedView(view, false);
        }
        if (recyclerView$f0J0.x()) {
            recyclerView$f0J0.L();
        } else if (recyclerView$f0J0.M()) {
            recyclerView$f0J0.e();
        }
        H(recyclerView$f0J0);
        if (this.h.N == null || recyclerView$f0J0.v()) {
            return;
        }
        this.h.N.j(recyclerView$f0J0);
    }

    public void H(RecyclerView$f0 recyclerView$f0) {
        boolean z;
        boolean z2 = false;
        boolean z3 = true;
        if (recyclerView$f0.x() || recyclerView$f0.a.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(recyclerView$f0.x());
            sb.append(" isAttached:");
            sb.append(recyclerView$f0.a.getParent() != null);
            sb.append(this.h.S());
            throw new IllegalArgumentException(sb.toString());
        }
        if (recyclerView$f0.y()) {
            throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + recyclerView$f0 + this.h.S());
        }
        if (recyclerView$f0.K()) {
            yt.a("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.", this.h.S());
            return;
        }
        boolean zH = recyclerView$f0.h();
        RecyclerView$h recyclerView$h = this.h.m;
        if ((recyclerView$h != null && zH && recyclerView$h.s(recyclerView$f0)) || recyclerView$f0.v()) {
            if (this.f <= 0 || recyclerView$f0.q(526)) {
                z = false;
            } else {
                int size = this.c.size();
                if (size >= this.f && size > 0) {
                    F(0);
                    size--;
                }
                if (RecyclerView.I0 && size > 0 && !this.h.j0.d(recyclerView$f0.c)) {
                    int i = size - 1;
                    while (i >= 0) {
                        if (!this.h.j0.d(((RecyclerView$f0) this.c.get(i)).c)) {
                            break;
                        } else {
                            i--;
                        }
                    }
                    size = i + 1;
                }
                this.c.add(size, recyclerView$f0);
                z = true;
            }
            if (z) {
                z3 = false;
            } else {
                a(recyclerView$f0, true);
            }
            z2 = z;
        } else {
            z3 = false;
        }
        this.h.g.q(recyclerView$f0);
        if (z2 || z3 || !zH) {
            return;
        }
        pv3.a(recyclerView$f0.a);
        recyclerView$f0.s = null;
        recyclerView$f0.r = null;
    }

    public void I(View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (!recyclerView$f0J0.q(12) && recyclerView$f0J0.z() && !this.h.p(recyclerView$f0J0)) {
            if (this.b == null) {
                this.b = new ArrayList();
            }
            recyclerView$f0J0.I(this, true);
            this.b.add(recyclerView$f0J0);
            return;
        }
        if (recyclerView$f0J0.u() && !recyclerView$f0J0.w() && !this.h.m.k()) {
            yt.a("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.", this.h.S());
        } else {
            recyclerView$f0J0.I(this, false);
            this.a.add(recyclerView$f0J0);
        }
    }

    public void J(RecyclerView$v recyclerView$v) {
        B(this.h.m);
        RecyclerView$v recyclerView$v2 = this.g;
        if (recyclerView$v2 != null) {
            recyclerView$v2.d();
        }
        this.g = recyclerView$v;
        if (recyclerView$v != null && this.h.getAdapter() != null) {
            this.g.a();
        }
        u();
    }

    public void L(int i) {
        this.e = i;
        P();
    }

    public final boolean M(RecyclerView$f0 recyclerView$f0, int i, int i2, long j) {
        recyclerView$f0.s = null;
        recyclerView$f0.r = this.h;
        int iM = recyclerView$f0.m();
        long nanoTime = this.h.getNanoTime();
        if (j != Long.MAX_VALUE && !this.g.m(iM, nanoTime, j)) {
            return false;
        }
        this.h.m.c(recyclerView$f0, i);
        this.g.f(recyclerView$f0.m(), this.h.getNanoTime() - nanoTime);
        b(recyclerView$f0);
        if (!this.h.k0.e()) {
            return true;
        }
        recyclerView$f0.g = i2;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:19:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x0043  */
    /* JADX WARN: Code duplicated, block: B:22:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:67:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0157  */
    /* JADX WARN: Code duplicated, block: B:75:0x015d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0188  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194  */
    /* JADX WARN: Code duplicated, block: B:87:0x019a  */
    /* JADX WARN: Code duplicated, block: B:88:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:91:0x01af A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x01b2  */
    public RecyclerView$f0 N(int i, boolean z, long j) {
        RecyclerView$f0 recyclerView$f0E;
        boolean z2;
        boolean z3;
        RecyclerView$f0 recyclerView$f0;
        boolean zM;
        ViewGroup$LayoutParams layoutParams;
        RecyclerView recyclerView;
        RecyclerView$q recyclerView$q;
        int iM;
        RecyclerView recyclerViewY;
        if (i < 0 || i >= this.h.k0.b()) {
            throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + this.h.k0.b() + this.h.S());
        }
        if (this.h.k0.e()) {
            recyclerView$f0E = h(i);
            if (recyclerView$f0E != null) {
                z2 = true;
            }
            if (recyclerView$f0E == null && (recyclerView$f0E = m(i, z)) != null) {
                if (Q(recyclerView$f0E)) {
                    z2 = true;
                } else {
                    if (!z) {
                        recyclerView$f0E.b(4);
                        if (recyclerView$f0E.x()) {
                            this.h.removeDetachedView(recyclerView$f0E.a, false);
                            recyclerView$f0E.L();
                        } else if (recyclerView$f0E.M()) {
                            recyclerView$f0E.e();
                        }
                        H(recyclerView$f0E);
                    }
                    recyclerView$f0E = null;
                }
            }
            if (recyclerView$f0E == null) {
                iM = this.h.e.m(i);
                if (iM >= 0 || iM >= this.h.m.g()) {
                    h44.a("Inconsistency detected. Invalid item position ", i, "(offset:", iM, ").state:", this.h.k0.b(), this.h.S());
                    return null;
                }
                int i2 = this.h.m.i(iM);
                if (this.h.m.k() && (recyclerView$f0E = l(this.h.m.h(iM), i2, z)) != null) {
                    recyclerView$f0E.c = iM;
                    z2 = true;
                }
                if (recyclerView$f0E == null) {
                    RecyclerView$f0 recyclerView$f0H = i().h(i2);
                    if (recyclerView$f0H != null) {
                        recyclerView$f0H.E();
                        if (RecyclerView.F0) {
                            r(recyclerView$f0H);
                        }
                    }
                    recyclerView$f0E = recyclerView$f0H;
                }
                if (recyclerView$f0E == null) {
                    long nanoTime = this.h.getNanoTime();
                    if (j != Long.MAX_VALUE && !this.g.n(i2, nanoTime, j)) {
                        return null;
                    }
                    RecyclerView recyclerView2 = this.h;
                    recyclerView$f0E = recyclerView2.m.e(recyclerView2, i2);
                    if (RecyclerView.I0 && (recyclerViewY = RecyclerView.Y(recyclerView$f0E.a)) != null) {
                        recyclerView$f0E.b = new WeakReference(recyclerViewY);
                    }
                    this.g.g(i2, this.h.getNanoTime() - nanoTime);
                }
            }
            z3 = z2;
            if (z3 && !this.h.k0.e() && recyclerView$f0E.q(8192)) {
                recyclerView$f0E.G(0, 8192);
                if (this.h.k0.k) {
                    int iE = RecyclerView$m.e(recyclerView$f0E) | 4096;
                    RecyclerView recyclerView3 = this.h;
                    this.h.W0(recyclerView$f0E, recyclerView3.N.t(recyclerView3.k0, recyclerView$f0E, iE, recyclerView$f0E.p()));
                }
            }
            if (this.h.k0.e() || !recyclerView$f0E.t()) {
                if (recyclerView$f0E.t() || recyclerView$f0E.A() || recyclerView$f0E.u()) {
                    recyclerView$f0 = recyclerView$f0E;
                    zM = M(recyclerView$f0, this.h.e.m(i), i, j);
                }
                layoutParams = recyclerView$f0.a.getLayoutParams();
                recyclerView = this.h;
                if (layoutParams == null) {
                    recyclerView$q = (RecyclerView$q) recyclerView.generateDefaultLayoutParams();
                    recyclerView$f0.a.setLayoutParams(recyclerView$q);
                } else if (recyclerView.checkLayoutParams(layoutParams)) {
                    recyclerView$q = (RecyclerView$q) layoutParams;
                } else {
                    recyclerView$q = (RecyclerView$q) this.h.generateLayoutParams(layoutParams);
                    recyclerView$f0.a.setLayoutParams(recyclerView$q);
                }
                recyclerView$q.a = recyclerView$f0;
                recyclerView$q.d = !z3 && zM;
                return recyclerView$f0;
            }
            recyclerView$f0E.g = i;
            recyclerView$f0 = recyclerView$f0E;
            zM = false;
            layoutParams = recyclerView$f0.a.getLayoutParams();
            recyclerView = this.h;
            if (layoutParams == null) {
                recyclerView$q = (RecyclerView$q) recyclerView.generateDefaultLayoutParams();
                recyclerView$f0.a.setLayoutParams(recyclerView$q);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                recyclerView$q = (RecyclerView$q) this.h.generateLayoutParams(layoutParams);
                recyclerView$f0.a.setLayoutParams(recyclerView$q);
            } else {
                recyclerView$q = (RecyclerView$q) layoutParams;
            }
            recyclerView$q.a = recyclerView$f0;
            recyclerView$q.d = !z3 && zM;
            return recyclerView$f0;
        }
        recyclerView$f0E = null;
        z2 = false;
        if (recyclerView$f0E == null) {
            if (Q(recyclerView$f0E)) {
                if (!z) {
                    recyclerView$f0E.b(4);
                    if (recyclerView$f0E.x()) {
                        this.h.removeDetachedView(recyclerView$f0E.a, false);
                        recyclerView$f0E.L();
                    } else if (recyclerView$f0E.M()) {
                        recyclerView$f0E.e();
                    }
                    H(recyclerView$f0E);
                }
                recyclerView$f0E = null;
            } else {
                z2 = true;
            }
        }
        if (recyclerView$f0E == null) {
            iM = this.h.e.m(i);
            if (iM >= 0) {
            }
            h44.a("Inconsistency detected. Invalid item position ", i, "(offset:", iM, ").state:", this.h.k0.b(), this.h.S());
            return null;
        }
        z3 = z2;
        if (z3) {
            recyclerView$f0E.G(0, 8192);
            if (this.h.k0.k) {
                int iE2 = RecyclerView$m.e(recyclerView$f0E) | 4096;
                RecyclerView recyclerView4 = this.h;
                this.h.W0(recyclerView$f0E, recyclerView4.N.t(recyclerView4.k0, recyclerView$f0E, iE2, recyclerView$f0E.p()));
            }
        }
        if (this.h.k0.e()) {
            if (recyclerView$f0E.t()) {
            }
            recyclerView$f0 = recyclerView$f0E;
            zM = M(recyclerView$f0, this.h.e.m(i), i, j);
        } else {
            if (recyclerView$f0E.t()) {
            }
            recyclerView$f0 = recyclerView$f0E;
            zM = M(recyclerView$f0, this.h.e.m(i), i, j);
        }
        layoutParams = recyclerView$f0.a.getLayoutParams();
        recyclerView = this.h;
        if (layoutParams == null) {
            recyclerView$q = (RecyclerView$q) recyclerView.generateDefaultLayoutParams();
            recyclerView$f0.a.setLayoutParams(recyclerView$q);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            recyclerView$q = (RecyclerView$q) this.h.generateLayoutParams(layoutParams);
            recyclerView$f0.a.setLayoutParams(recyclerView$q);
        } else {
            recyclerView$q = (RecyclerView$q) layoutParams;
        }
        recyclerView$q.a = recyclerView$f0;
        recyclerView$q.d = !z3 && zM;
        return recyclerView$f0;
    }

    public void O(RecyclerView$f0 recyclerView$f0) {
        if (recyclerView$f0.o) {
            this.b.remove(recyclerView$f0);
        } else {
            this.a.remove(recyclerView$f0);
        }
        recyclerView$f0.n = null;
        recyclerView$f0.o = false;
        recyclerView$f0.e();
    }

    public void P() {
        RecyclerView$p recyclerView$p = this.h.n;
        this.f = this.e + (recyclerView$p != null ? recyclerView$p.m : 0);
        for (int size = this.c.size() - 1; size >= 0 && this.c.size() > this.f; size--) {
            F(size);
        }
    }

    public boolean Q(RecyclerView$f0 recyclerView$f0) {
        if (recyclerView$f0.w()) {
            return this.h.k0.e();
        }
        int i = recyclerView$f0.c;
        if (i < 0 || i >= this.h.m.g()) {
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + recyclerView$f0 + this.h.S());
        }
        if (this.h.k0.e() || this.h.m.i(recyclerView$f0.c) == recyclerView$f0.m()) {
            return !this.h.m.k() || recyclerView$f0.l() == this.h.m.h(recyclerView$f0.c);
        }
        return false;
    }

    public void R(int i, int i2) {
        int i3;
        int i4 = i2 + i;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.c.get(size);
            if (recyclerView$f0 != null && (i3 = recyclerView$f0.c) >= i && i3 < i4) {
                recyclerView$f0.b(2);
                F(size);
            }
        }
    }

    public void a(RecyclerView$f0 recyclerView$f0, boolean z) {
        RecyclerView.r(recyclerView$f0);
        View view = recyclerView$f0.a;
        l lVar = this.h.r0;
        if (lVar != null) {
            x1 x1VarN = lVar.n();
            va5.d0(view, x1VarN instanceof l$a ? ((l$a) x1VarN).n(view) : null);
        }
        if (z) {
            g(recyclerView$f0);
        }
        recyclerView$f0.s = null;
        recyclerView$f0.r = null;
        i().k(recyclerView$f0);
    }

    public final void b(RecyclerView$f0 recyclerView$f0) {
        if (this.h.x0()) {
            View view = recyclerView$f0.a;
            if (va5.v(view) == 0) {
                va5.l0(view, 1);
            }
            l lVar = this.h.r0;
            if (lVar == null) {
                return;
            }
            x1 x1VarN = lVar.n();
            if (x1VarN instanceof l$a) {
                ((l$a) x1VarN).o(view);
            }
            va5.d0(view, x1VarN);
        }
    }

    public void c() {
        this.a.clear();
        E();
    }

    public void d() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            ((RecyclerView$f0) this.c.get(i)).c();
        }
        int size2 = this.a.size();
        for (int i2 = 0; i2 < size2; i2++) {
            ((RecyclerView$f0) this.a.get(i2)).c();
        }
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                ((RecyclerView$f0) this.b.get(i3)).c();
            }
        }
    }

    public void e() {
        this.a.clear();
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public int f(int i) {
        if (i >= 0 && i < this.h.k0.b()) {
            return !this.h.k0.e() ? i : this.h.e.m(i);
        }
        he.a("invalid position ", i, ". State item count is ", this.h.k0.b(), this.h.S());
        return 0;
    }

    public void g(RecyclerView$f0 recyclerView$f0) {
        this.h.getClass();
        int size = this.h.o.size();
        RecyclerView recyclerView = this.h;
        if (size > 0) {
            ch5.a(recyclerView.o.get(0));
            throw null;
        }
        RecyclerView$h recyclerView$h = recyclerView.m;
        if (recyclerView$h != null) {
            recyclerView$h.v(recyclerView$f0);
        }
        RecyclerView recyclerView2 = this.h;
        if (recyclerView2.k0 != null) {
            recyclerView2.g.q(recyclerView$f0);
        }
    }

    public RecyclerView$f0 h(int i) {
        int size;
        int iM;
        ArrayList arrayList = this.b;
        if (arrayList != null && (size = arrayList.size()) != 0) {
            for (int i2 = 0; i2 < size; i2++) {
                RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.b.get(i2);
                if (!recyclerView$f0.M() && recyclerView$f0.n() == i) {
                    recyclerView$f0.b(32);
                    return recyclerView$f0;
                }
            }
            if (this.h.m.k() && (iM = this.h.e.m(i)) > 0 && iM < this.h.m.g()) {
                long jH = this.h.m.h(iM);
                for (int i3 = 0; i3 < size; i3++) {
                    RecyclerView$f0 recyclerView$f1 = (RecyclerView$f0) this.b.get(i3);
                    if (!recyclerView$f1.M() && recyclerView$f1.l() == jH) {
                        recyclerView$f1.b(32);
                        return recyclerView$f1;
                    }
                }
            }
        }
        return null;
    }

    public RecyclerView$v i() {
        if (this.g == null) {
            this.g = new RecyclerView$v();
            u();
        }
        return this.g;
    }

    public int j() {
        return this.a.size();
    }

    public List k() {
        return this.d;
    }

    public RecyclerView$f0 l(long j, int i, boolean z) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.a.get(size);
            if (recyclerView$f0.l() == j && !recyclerView$f0.M()) {
                if (i == recyclerView$f0.m()) {
                    recyclerView$f0.b(32);
                    if (recyclerView$f0.w() && !this.h.k0.e()) {
                        recyclerView$f0.G(2, 14);
                    }
                    return recyclerView$f0;
                }
                if (!z) {
                    this.a.remove(size);
                    this.h.removeDetachedView(recyclerView$f0.a, false);
                    D(recyclerView$f0.a);
                }
            }
        }
        int size2 = this.c.size();
        while (true) {
            size2--;
            if (size2 < 0) {
                return null;
            }
            RecyclerView$f0 recyclerView$f1 = (RecyclerView$f0) this.c.get(size2);
            if (recyclerView$f1.l() == j && !recyclerView$f1.s()) {
                if (i == recyclerView$f1.m()) {
                    if (!z) {
                        this.c.remove(size2);
                    }
                    return recyclerView$f1;
                }
                if (!z) {
                    F(size2);
                    return null;
                }
            }
        }
    }

    public RecyclerView$f0 m(int i, boolean z) {
        View viewE;
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.a.get(i2);
            if (!recyclerView$f0.M() && recyclerView$f0.n() == i && !recyclerView$f0.u() && (this.h.k0.h || !recyclerView$f0.w())) {
                recyclerView$f0.b(32);
                return recyclerView$f0;
            }
        }
        if (z || (viewE = this.h.f.e(i)) == null) {
            int size2 = this.c.size();
            for (int i3 = 0; i3 < size2; i3++) {
                RecyclerView$f0 recyclerView$f1 = (RecyclerView$f0) this.c.get(i3);
                if (!recyclerView$f1.u() && recyclerView$f1.n() == i && !recyclerView$f1.s()) {
                    if (!z) {
                        this.c.remove(i3);
                    }
                    return recyclerView$f1;
                }
            }
            return null;
        }
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(viewE);
        this.h.f.s(viewE);
        int iM = this.h.f.m(viewE);
        if (iM != -1) {
            this.h.f.d(iM);
            I(viewE);
            recyclerView$f0J0.b(8224);
            return recyclerView$f0J0;
        }
        StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
        sb.append(recyclerView$f0J0);
        e44.a(sb, this.h.S());
        return null;
    }

    public View n(int i) {
        return ((RecyclerView$f0) this.a.get(i)).a;
    }

    public View o(int i) {
        return p(i, false);
    }

    public View p(int i, boolean z) {
        return N(i, z, Long.MAX_VALUE).a;
    }

    public final void q(ViewGroup viewGroup, boolean z) {
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = viewGroup.getChildAt(childCount);
            if (childAt instanceof ViewGroup) {
                q((ViewGroup) childAt, true);
            }
        }
        if (z) {
            if (viewGroup.getVisibility() == 4) {
                viewGroup.setVisibility(0);
                viewGroup.setVisibility(4);
            } else {
                int visibility = viewGroup.getVisibility();
                viewGroup.setVisibility(4);
                viewGroup.setVisibility(visibility);
            }
        }
    }

    public final void r(RecyclerView$f0 recyclerView$f0) {
        View view = recyclerView$f0.a;
        if (view instanceof ViewGroup) {
            q((ViewGroup) view, false);
        }
    }

    public void s() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            RecyclerView$q recyclerView$q = (RecyclerView$q) ((RecyclerView$f0) this.c.get(i)).a.getLayoutParams();
            if (recyclerView$q != null) {
                recyclerView$q.c = true;
            }
        }
    }

    public void t() {
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.c.get(i);
            if (recyclerView$f0 != null) {
                recyclerView$f0.b(6);
                recyclerView$f0.a(null);
            }
        }
        RecyclerView$h recyclerView$h = this.h.m;
        if (recyclerView$h == null || !recyclerView$h.k()) {
            E();
        }
    }

    public final void u() {
        if (this.g != null) {
            RecyclerView recyclerView = this.h;
            if (recyclerView.m == null || !recyclerView.isAttachedToWindow()) {
                return;
            }
            this.g.b(this.h.m);
        }
    }

    public void v(int i, int i2) {
        int size = this.c.size();
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.c.get(i3);
            if (recyclerView$f0 != null && recyclerView$f0.c >= i) {
                recyclerView$f0.B(i2, false);
            }
        }
    }

    public void w(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        if (i < i2) {
            i3 = -1;
            i5 = i;
            i4 = i2;
        } else {
            i3 = 1;
            i4 = i;
            i5 = i2;
        }
        int size = this.c.size();
        for (int i7 = 0; i7 < size; i7++) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.c.get(i7);
            if (recyclerView$f0 != null && (i6 = recyclerView$f0.c) >= i5 && i6 <= i4) {
                if (i6 == i) {
                    recyclerView$f0.B(i2 - i, false);
                } else {
                    recyclerView$f0.B(i3, false);
                }
            }
        }
    }

    public void x(int i, int i2, boolean z) {
        int i3 = i + i2;
        for (int size = this.c.size() - 1; size >= 0; size--) {
            RecyclerView$f0 recyclerView$f0 = (RecyclerView$f0) this.c.get(size);
            if (recyclerView$f0 != null) {
                int i4 = recyclerView$f0.c;
                if (i4 >= i3) {
                    recyclerView$f0.B(-i2, z);
                } else if (i4 >= i) {
                    recyclerView$f0.b(8);
                    F(size);
                }
            }
        }
    }

    public void y(RecyclerView$h recyclerView$h, RecyclerView$h recyclerView$h2, boolean z) {
        c();
        C(recyclerView$h, true);
        i().j(recyclerView$h, recyclerView$h2, z);
        u();
    }

    public void z() {
        u();
    }

    public void K(RecyclerView$d0 recyclerView$d0) {
    }
}
