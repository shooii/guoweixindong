package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$d implements q$b {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$d(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.q$b
    public void a(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        this.a.l(recyclerView$f0, recyclerView$m$b, recyclerView$m$b2);
    }

    @Override // androidx.recyclerview.widget.q$b
    public void b(RecyclerView$f0 recyclerView$f0) {
        RecyclerView recyclerView = this.a;
        recyclerView.n.m1(recyclerView$f0.a, recyclerView.c);
    }

    @Override // androidx.recyclerview.widget.q$b
    public void c(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        this.a.c.O(recyclerView$f0);
        this.a.n(recyclerView$f0, recyclerView$m$b, recyclerView$m$b2);
    }

    @Override // androidx.recyclerview.widget.q$b
    public void d(RecyclerView$f0 recyclerView$f0, RecyclerView$m$b recyclerView$m$b, RecyclerView$m$b recyclerView$m$b2) {
        recyclerView$f0.H(false);
        RecyclerView recyclerView = this.a;
        if (recyclerView.E) {
            if (recyclerView.N.b(recyclerView$f0, recyclerView$f0, recyclerView$m$b, recyclerView$m$b2)) {
                this.a.R0();
            }
        } else if (recyclerView.N.d(recyclerView$f0, recyclerView$m$b, recyclerView$m$b2)) {
            this.a.R0();
        }
    }
}
