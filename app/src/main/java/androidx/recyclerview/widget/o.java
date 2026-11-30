package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class o extends RecyclerView$s {
    public RecyclerView a;
    public Scroller b;
    public final RecyclerView$u c = new o$a(this);

    @Override // androidx.recyclerview.widget.RecyclerView$s
    public boolean a(int i, int i2) {
        RecyclerView$p layoutManager = this.a.getLayoutManager();
        if (layoutManager == null || this.a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.a.getMinFlingVelocity();
        return (Math.abs(i2) > minFlingVelocity || Math.abs(i) > minFlingVelocity) && i(layoutManager, i, i2);
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            e();
        }
        this.a = recyclerView;
        if (recyclerView != null) {
            h();
            this.b = new Scroller(this.a.getContext(), new DecelerateInterpolator());
            j();
        }
    }

    public abstract int[] c(RecyclerView$p recyclerView$p, View view);

    public abstract RecyclerView$a0 d(RecyclerView$p recyclerView$p);

    public final void e() {
        this.a.f1(this.c);
        this.a.setOnFlingListener(null);
    }

    public abstract View f(RecyclerView$p recyclerView$p);

    public abstract int g(RecyclerView$p recyclerView$p, int i, int i2);

    public final void h() {
        if (this.a.getOnFlingListener() != null) {
            uk5.a("An instance of OnFlingListener already set.");
        } else {
            this.a.k(this.c);
            this.a.setOnFlingListener(this);
        }
    }

    public final boolean i(RecyclerView$p recyclerView$p, int i, int i2) {
        RecyclerView$a0 recyclerView$a0D;
        int iG;
        if (!(recyclerView$p instanceof RecyclerView$a0$b) || (recyclerView$a0D = d(recyclerView$p)) == null || (iG = g(recyclerView$p, i, i2)) == -1) {
            return false;
        }
        recyclerView$a0D.p(iG);
        recyclerView$p.J1(recyclerView$a0D);
        return true;
    }

    public void j() {
        RecyclerView$p layoutManager;
        View viewF;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewF = f(layoutManager)) == null) {
            return;
        }
        int[] iArrC = c(layoutManager, viewF);
        int i = iArrC[0];
        if (i == 0 && iArrC[1] == 0) {
            return;
        }
        this.a.t1(i, iArrC[1]);
    }
}
