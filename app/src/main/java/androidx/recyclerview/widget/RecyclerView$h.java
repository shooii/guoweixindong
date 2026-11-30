package androidx.recyclerview.widget;

import android.view.ViewGroup;
import android.view.ViewGroup$LayoutParams;
import defpackage.y15;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class RecyclerView$h {
    public final RecyclerView$i a = new RecyclerView$i();
    public boolean b = false;
    public RecyclerView$h$a c = RecyclerView$h$a.ALLOW;

    public final void c(RecyclerView$f0 recyclerView$f0, int i) {
        boolean z = recyclerView$f0.s == null;
        if (z) {
            recyclerView$f0.c = i;
            if (k()) {
                recyclerView$f0.e = h(i);
            }
            recyclerView$f0.G(1, 519);
            y15.a("RV OnBindView");
        }
        recyclerView$f0.s = this;
        p(recyclerView$f0, i, recyclerView$f0.p());
        if (z) {
            recyclerView$f0.d();
            ViewGroup$LayoutParams layoutParams = recyclerView$f0.a.getLayoutParams();
            if (layoutParams instanceof RecyclerView$q) {
                ((RecyclerView$q) layoutParams).c = true;
            }
            y15.b();
        }
    }

    public boolean d() {
        int i = RecyclerView$g.a[this.c.ordinal()];
        return i != 1 && (i != 2 || g() > 0);
    }

    public final RecyclerView$f0 e(ViewGroup viewGroup, int i) {
        try {
            y15.a("RV CreateView");
            RecyclerView$f0 recyclerView$f0Q = q(viewGroup, i);
            if (recyclerView$f0Q.a.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            recyclerView$f0Q.f = i;
            y15.b();
            return recyclerView$f0Q;
        } catch (Throwable th) {
            y15.b();
            throw th;
        }
    }

    public int f(RecyclerView$h recyclerView$h, RecyclerView$f0 recyclerView$f0, int i) {
        if (recyclerView$h == this) {
            return i;
        }
        return -1;
    }

    public abstract int g();

    public long h(int i) {
        return -1L;
    }

    public int i(int i) {
        return 0;
    }

    public final boolean j() {
        return this.a.a();
    }

    public final boolean k() {
        return this.b;
    }

    public final void l() {
        this.a.b();
    }

    public final void m(int i) {
        this.a.c(i, 1);
    }

    public abstract void o(RecyclerView$f0 recyclerView$f0, int i);

    public void p(RecyclerView$f0 recyclerView$f0, int i, List list) {
        o(recyclerView$f0, i);
    }

    public abstract RecyclerView$f0 q(ViewGroup viewGroup, int i);

    public boolean s(RecyclerView$f0 recyclerView$f0) {
        return false;
    }

    public void w(RecyclerView$j recyclerView$j) {
        this.a.registerObserver(recyclerView$j);
    }

    public void x(boolean z) {
        if (j()) {
            uk5.a("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.b = z;
        }
    }

    public void y(RecyclerView$j recyclerView$j) {
        this.a.unregisterObserver(recyclerView$j);
    }

    public void n(RecyclerView recyclerView) {
    }

    public void r(RecyclerView recyclerView) {
    }

    public void t(RecyclerView$f0 recyclerView$f0) {
    }

    public void u(RecyclerView$f0 recyclerView$f0) {
    }

    public void v(RecyclerView$f0 recyclerView$f0) {
    }
}
