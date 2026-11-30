package androidx.recyclerview.widget;

import defpackage.va5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$y extends RecyclerView$j {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$y(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$j
    public void a() {
        this.a.o(null);
        RecyclerView recyclerView = this.a;
        recyclerView.k0.g = true;
        recyclerView.U0(true);
        if (this.a.e.p()) {
            return;
        }
        this.a.requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView$j
    public void c(int i, int i2, Object obj) {
        this.a.o(null);
        if (this.a.e.r(i, i2, obj)) {
            d();
        }
    }

    public void d() {
        if (RecyclerView.H0) {
            RecyclerView recyclerView = this.a;
            if (recyclerView.t && recyclerView.s) {
                va5.V(recyclerView, recyclerView.i);
                return;
            }
        }
        RecyclerView recyclerView2 = this.a;
        recyclerView2.B = true;
        recyclerView2.requestLayout();
    }
}
