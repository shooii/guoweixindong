package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$n implements RecyclerView$m$a {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$n(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$m$a
    public void a(RecyclerView$f0 recyclerView$f0) {
        recyclerView$f0.H(true);
        if (recyclerView$f0.h != null && recyclerView$f0.i == null) {
            recyclerView$f0.h = null;
        }
        recyclerView$f0.i = null;
        if (recyclerView$f0.J() || this.a.c1(recyclerView$f0.a) || !recyclerView$f0.y()) {
            return;
        }
        this.a.removeDetachedView(recyclerView$f0.a, false);
    }
}
