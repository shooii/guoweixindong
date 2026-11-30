package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup$MarginLayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$p$a implements p$b {
    public final /* synthetic */ RecyclerView$p a;

    public RecyclerView$p$a(RecyclerView$p recyclerView$p) {
        this.a = recyclerView$p;
    }

    @Override // androidx.recyclerview.widget.p$b
    public View a(int i) {
        return this.a.I(i);
    }

    @Override // androidx.recyclerview.widget.p$b
    public int b(View view) {
        return this.a.Q(view) - ((ViewGroup$MarginLayoutParams) ((RecyclerView$q) view.getLayoutParams())).leftMargin;
    }

    @Override // androidx.recyclerview.widget.p$b
    public int c() {
        return this.a.e0();
    }

    @Override // androidx.recyclerview.widget.p$b
    public int d() {
        return this.a.o0() - this.a.f0();
    }

    @Override // androidx.recyclerview.widget.p$b
    public int e(View view) {
        return this.a.T(view) + ((ViewGroup$MarginLayoutParams) ((RecyclerView$q) view.getLayoutParams())).rightMargin;
    }
}
