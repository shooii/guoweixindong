package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class n extends RecyclerView$m {
    public boolean g = true;

    public final void A(RecyclerView$f0 recyclerView$f0) {
        I(recyclerView$f0);
        h(recyclerView$f0);
    }

    public final void B(RecyclerView$f0 recyclerView$f0) {
        J(recyclerView$f0);
    }

    public final void C(RecyclerView$f0 recyclerView$f0, boolean z) {
        K(recyclerView$f0, z);
        h(recyclerView$f0);
    }

    public final void D(RecyclerView$f0 recyclerView$f0, boolean z) {
        L(recyclerView$f0, z);
    }

    public final void E(RecyclerView$f0 recyclerView$f0) {
        M(recyclerView$f0);
        h(recyclerView$f0);
    }

    public final void F(RecyclerView$f0 recyclerView$f0) {
        N(recyclerView$f0);
    }

    public final void G(RecyclerView$f0 recyclerView$f0) {
        O(recyclerView$f0);
        h(recyclerView$f0);
    }

    public final void H(RecyclerView$f0 recyclerView$f0) {
        P(recyclerView$f0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean a(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        int i;
        int i2;
        return (recyclerView$m$b == null || ((i = recyclerView$m$b.a) == (i2 = recyclerView$m$b2.a) && recyclerView$m$b.b == recyclerView$m$b2.b)) ? w(recyclerView$f0) : y(recyclerView$f0, i, recyclerView$m$b.b, i2, recyclerView$m$b2.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean b(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        int i;
        int i2 = recyclerView$m$b.a;
        int i3 = recyclerView$m$b.b;
        if (recyclerView$f1.K()) {
            i = recyclerView$m$b.a;
        } else {
            i = recyclerView$m$b2.a;
            recyclerView$m$b = recyclerView$m$b2;
        }
        return x(recyclerView$f0, recyclerView$f1, i2, i3, i, recyclerView$m$b.b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean c(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        int i = recyclerView$m$b.a;
        int i2 = recyclerView$m$b.b;
        View view = recyclerView$f0.a;
        int left = recyclerView$m$b2 == null ? view.getLeft() : recyclerView$m$b2.a;
        int top = recyclerView$m$b2 == null ? view.getTop() : recyclerView$m$b2.b;
        if (recyclerView$f0.w() || (i == left && i2 == top)) {
            return z(recyclerView$f0);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return y(recyclerView$f0, i, i2, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean d(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        int i = recyclerView$m$b.a;
        int i2 = recyclerView$m$b2.a;
        if (i != i2 || recyclerView$m$b.b != recyclerView$m$b2.b) {
            return y(recyclerView$f0, i, recyclerView$m$b.b, i2, recyclerView$m$b2.b);
        }
        E(recyclerView$f0);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m
    public boolean f(RecyclerView$f0 recyclerView$f0) {
        return !this.g || recyclerView$f0.u();
    }

    public abstract boolean w(RecyclerView$f0 recyclerView$f0);

    public abstract boolean x(RecyclerView$f0 recyclerView$f0, RecyclerView$f0 recyclerView$f1, int i, int i2, int i3, int i4);

    public abstract boolean y(RecyclerView$f0 recyclerView$f0, int i, int i2, int i3, int i4);

    public abstract boolean z(RecyclerView$f0 recyclerView$f0);

    public void I(RecyclerView$f0 recyclerView$f0) {
    }

    public void J(RecyclerView$f0 recyclerView$f0) {
    }

    public void M(RecyclerView$f0 recyclerView$f0) {
    }

    public void N(RecyclerView$f0 recyclerView$f0) {
    }

    public void O(RecyclerView$f0 recyclerView$f0) {
    }

    public void P(RecyclerView$f0 recyclerView$f0) {
    }

    public void K(RecyclerView$f0 recyclerView$f0, boolean z) {
    }

    public void L(RecyclerView$f0 recyclerView$f0, boolean z) {
    }
}
