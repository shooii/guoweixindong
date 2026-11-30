package defpackage;

import android.view.ViewParent;
import androidx.lifecycle.g$b;
import androidx.lifecycle.i;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$j;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xt1$g {
    public ViewPager2$i a;
    public RecyclerView$j b;
    public i c;
    public ViewPager2 d;
    public long e = -1;
    public final /* synthetic */ xt1 f;

    public xt1$g(xt1 xt1Var) {
        this.f = xt1Var;
    }

    public final ViewPager2 a(RecyclerView recyclerView) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof ViewPager2) {
            return (ViewPager2) parent;
        }
        qh4.a("Expected ViewPager2 instance. Got: ", parent);
        return null;
    }

    public void b(RecyclerView recyclerView) {
        this.d = a(recyclerView);
        xt1$g$a xt1_g_a = new xt1$g$a(this);
        this.a = xt1_g_a;
        this.d.g(xt1_g_a);
        xt1$g$b xt1_g_b = new xt1$g$b(this);
        this.b = xt1_g_b;
        this.f.w(xt1_g_b);
        xt1$g$c xt1_g_c = new xt1$g$c(this);
        this.c = xt1_g_c;
        this.f.d.a(xt1_g_c);
    }

    public void c(RecyclerView recyclerView) {
        a(recyclerView).n(this.a);
        this.f.y(this.b);
        this.f.d.c(this.c);
        this.d = null;
    }

    public void d(boolean z) {
        int currentItem;
        ws1 ws1Var;
        if (this.f.S() || this.d.getScrollState() != 0 || this.f.f.f() || this.f.g() == 0 || (currentItem = this.d.getCurrentItem()) >= this.f.g()) {
            return;
        }
        long jH = this.f.h(currentItem);
        if ((jH != this.e || z) && (ws1Var = (ws1) this.f.f.d(jH)) != null && ws1Var.e0()) {
            this.e = jH;
            du1 du1VarM = this.f.e.m();
            ws1 ws1Var2 = null;
            for (int i = 0; i < this.f.f.k(); i++) {
                long jG = this.f.f.g(i);
                ws1 ws1Var3 = (ws1) this.f.f.l(i);
                if (ws1Var3.e0()) {
                    if (jG != this.e) {
                        du1VarM.q(ws1Var3, g$b.STARTED);
                    } else {
                        ws1Var2 = ws1Var3;
                    }
                    ws1Var3.F1(jG == this.e);
                }
            }
            if (ws1Var2 != null) {
                du1VarM.q(ws1Var2, g$b.RESUMED);
            }
            if (du1VarM.n()) {
                return;
            }
            du1VarM.i();
        }
    }
}
