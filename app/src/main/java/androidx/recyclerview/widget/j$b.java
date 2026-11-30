package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup$MarginLayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class j$b extends j {
    public j$b(RecyclerView$p recyclerView$p) {
        super(recyclerView$p, null);
    }

    @Override // androidx.recyclerview.widget.j
    public int d(View view) {
        return this.a.O(view) + ((ViewGroup$MarginLayoutParams) ((RecyclerView$q) view.getLayoutParams())).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.j
    public int e(View view) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        return this.a.R(view) + ((ViewGroup$MarginLayoutParams) recyclerView$q).topMargin + ((ViewGroup$MarginLayoutParams) recyclerView$q).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.j
    public int f(View view) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        return this.a.S(view) + ((ViewGroup$MarginLayoutParams) recyclerView$q).leftMargin + ((ViewGroup$MarginLayoutParams) recyclerView$q).rightMargin;
    }

    @Override // androidx.recyclerview.widget.j
    public int g(View view) {
        return this.a.U(view) - ((ViewGroup$MarginLayoutParams) ((RecyclerView$q) view.getLayoutParams())).topMargin;
    }

    @Override // androidx.recyclerview.widget.j
    public int h() {
        return this.a.W();
    }

    @Override // androidx.recyclerview.widget.j
    public int i() {
        return this.a.W() - this.a.d0();
    }

    @Override // androidx.recyclerview.widget.j
    public int j() {
        return this.a.d0();
    }

    @Override // androidx.recyclerview.widget.j
    public int k() {
        return this.a.X();
    }

    @Override // androidx.recyclerview.widget.j
    public int l() {
        return this.a.p0();
    }

    @Override // androidx.recyclerview.widget.j
    public int m() {
        return this.a.g0();
    }

    @Override // androidx.recyclerview.widget.j
    public int n() {
        return (this.a.W() - this.a.g0()) - this.a.d0();
    }

    @Override // androidx.recyclerview.widget.j
    public int p(View view) {
        this.a.n0(view, true, this.c);
        return this.c.bottom;
    }

    @Override // androidx.recyclerview.widget.j
    public int q(View view) {
        this.a.n0(view, true, this.c);
        return this.c.top;
    }

    @Override // androidx.recyclerview.widget.j
    public void r(int i) {
        this.a.D0(i);
    }
}
