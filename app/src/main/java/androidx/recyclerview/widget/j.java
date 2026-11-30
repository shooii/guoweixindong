package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class j {
    public final RecyclerView$p a;
    public int b;
    public final Rect c;

    public j(RecyclerView$p recyclerView$p) {
        this.b = Integer.MIN_VALUE;
        this.c = new Rect();
        this.a = recyclerView$p;
    }

    public static j a(RecyclerView$p recyclerView$p) {
        return new j$a(recyclerView$p);
    }

    public static j b(RecyclerView$p recyclerView$p, int i) {
        if (i == 0) {
            return a(recyclerView$p);
        }
        if (i == 1) {
            return c(recyclerView$p);
        }
        xm5.a("invalid orientation");
        return null;
    }

    public static j c(RecyclerView$p recyclerView$p) {
        return new j$b(recyclerView$p);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.b) {
            return 0;
        }
        return n() - this.b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i);

    public void s() {
        this.b = n();
    }

    public /* synthetic */ j(RecyclerView$p recyclerView$p, j$a j_a) {
        this(recyclerView$p);
    }
}
