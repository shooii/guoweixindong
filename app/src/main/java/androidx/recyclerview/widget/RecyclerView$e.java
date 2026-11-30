package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup$LayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$e implements b$b {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$e(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.b$b
    public View a(int i) {
        return this.a.getChildAt(i);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void b(View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0 != null) {
            recyclerView$f0J0.C(this.a);
        }
    }

    @Override // androidx.recyclerview.widget.b$b
    public int c() {
        return this.a.getChildCount();
    }

    @Override // androidx.recyclerview.widget.b$b
    public RecyclerView$f0 d(View view) {
        return RecyclerView.j0(view);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void e(int i) {
        RecyclerView$f0 recyclerView$f0J0;
        View viewA = a(i);
        if (viewA != null && (recyclerView$f0J0 = RecyclerView.j0(viewA)) != null) {
            if (recyclerView$f0J0.y() && !recyclerView$f0J0.K()) {
                throw new IllegalArgumentException("called detach on an already detached child " + recyclerView$f0J0 + this.a.S());
            }
            recyclerView$f0J0.b(256);
        }
        RecyclerView.c(this.a, i);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void f(View view, int i) {
        this.a.addView(view, i);
        this.a.B(view);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void g() {
        int iC = c();
        for (int i = 0; i < iC; i++) {
            View viewA = a(i);
            this.a.C(viewA);
            viewA.clearAnimation();
        }
        this.a.removeAllViews();
    }

    @Override // androidx.recyclerview.widget.b$b
    public int h(View view) {
        return this.a.indexOfChild(view);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void i(View view) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0 != null) {
            recyclerView$f0J0.D(this.a);
        }
    }

    @Override // androidx.recyclerview.widget.b$b
    public void j(int i) {
        View childAt = this.a.getChildAt(i);
        if (childAt != null) {
            this.a.C(childAt);
            childAt.clearAnimation();
        }
        this.a.removeViewAt(i);
    }

    @Override // androidx.recyclerview.widget.b$b
    public void k(View view, int i, ViewGroup$LayoutParams viewGroup$LayoutParams) {
        RecyclerView$f0 recyclerView$f0J0 = RecyclerView.j0(view);
        if (recyclerView$f0J0 != null) {
            if (!recyclerView$f0J0.y() && !recyclerView$f0J0.K()) {
                throw new IllegalArgumentException("Called attach on a child which is not detached: " + recyclerView$f0J0 + this.a.S());
            }
            recyclerView$f0J0.f();
        }
        RecyclerView.b(this.a, view, i, viewGroup$LayoutParams);
    }
}
