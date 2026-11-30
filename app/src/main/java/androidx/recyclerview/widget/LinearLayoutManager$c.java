package androidx.recyclerview.widget;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class LinearLayoutManager$c {
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int k;
    public boolean m;
    public boolean a = true;
    public int h = 0;
    public int i = 0;
    public boolean j = false;
    public List l = null;

    public void a() {
        b(null);
    }

    public void b(View view) {
        View viewF = f(view);
        if (viewF == null) {
            this.d = -1;
        } else {
            this.d = ((RecyclerView$q) viewF.getLayoutParams()).a();
        }
    }

    public boolean c(RecyclerView$b0 recyclerView$b0) {
        int i = this.d;
        return i >= 0 && i < recyclerView$b0.b();
    }

    public View d(RecyclerView$w recyclerView$w) {
        if (this.l != null) {
            return e();
        }
        View viewO = recyclerView$w.o(this.d);
        this.d += this.e;
        return viewO;
    }

    public final View e() {
        int size = this.l.size();
        for (int i = 0; i < size; i++) {
            View view = ((RecyclerView$f0) this.l.get(i)).a;
            RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
            if (!recyclerView$q.c() && this.d == recyclerView$q.a()) {
                b(view);
                return view;
            }
        }
        return null;
    }

    public View f(View view) {
        int iA;
        int size = this.l.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((RecyclerView$f0) this.l.get(i2)).a;
            RecyclerView$q recyclerView$q = (RecyclerView$q) view3.getLayoutParams();
            if (view3 != view && !recyclerView$q.c() && (iA = (recyclerView$q.a() - this.d) * this.e) >= 0 && iA < i) {
                if (iA == 0) {
                    return view3;
                }
                view2 = view3;
                i = iA;
            }
        }
        return view2;
    }
}
