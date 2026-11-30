package androidx.recyclerview.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class RecyclerView$f implements a$a {
    public final /* synthetic */ RecyclerView a;

    public RecyclerView$f(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // androidx.recyclerview.widget.a$a
    public void a(int i, int i2) {
        this.a.H0(i, i2);
        this.a.n0 = true;
    }

    @Override // androidx.recyclerview.widget.a$a
    public void b(a$b a_b) {
        i(a_b);
    }

    @Override // androidx.recyclerview.widget.a$a
    public void c(a$b a_b) {
        i(a_b);
    }

    @Override // androidx.recyclerview.widget.a$a
    public void d(int i, int i2) {
        this.a.I0(i, i2, false);
        this.a.n0 = true;
    }

    @Override // androidx.recyclerview.widget.a$a
    public void e(int i, int i2, Object obj) {
        this.a.F1(i, i2, obj);
        this.a.o0 = true;
    }

    @Override // androidx.recyclerview.widget.a$a
    public RecyclerView$f0 f(int i) {
        RecyclerView$f0 recyclerView$f0C0 = this.a.c0(i, true);
        if (recyclerView$f0C0 == null || this.a.f.n(recyclerView$f0C0.a)) {
            return null;
        }
        return recyclerView$f0C0;
    }

    @Override // androidx.recyclerview.widget.a$a
    public void g(int i, int i2) {
        this.a.G0(i, i2);
        this.a.n0 = true;
    }

    @Override // androidx.recyclerview.widget.a$a
    public void h(int i, int i2) {
        this.a.I0(i, i2, true);
        RecyclerView recyclerView = this.a;
        recyclerView.n0 = true;
        recyclerView.k0.d += i2;
    }

    public void i(a$b a_b) {
        int i = a_b.a;
        if (i == 1) {
            RecyclerView recyclerView = this.a;
            recyclerView.n.R0(recyclerView, a_b.b, a_b.d);
            return;
        }
        if (i == 2) {
            RecyclerView recyclerView2 = this.a;
            recyclerView2.n.U0(recyclerView2, a_b.b, a_b.d);
        } else if (i == 4) {
            RecyclerView recyclerView3 = this.a;
            recyclerView3.n.W0(recyclerView3, a_b.b, a_b.d, a_b.c);
        } else {
            if (i != 8) {
                return;
            }
            RecyclerView recyclerView4 = this.a;
            recyclerView4.n.T0(recyclerView4, a_b.b, a_b.d, 1);
        }
    }
}
