package defpackage;

import androidx.recyclerview.widget.RecyclerView$h;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sb5 extends y21 {
    @Override // defpackage.y21
    public /* bridge */ /* synthetic */ rn$b a(Object obj, Object obj2) {
        return e((ViewPager2) obj, (RecyclerView$h) obj2);
    }

    @Override // defpackage.y21
    public /* bridge */ /* synthetic */ Object b(Object obj) {
        return f((ViewPager2) obj);
    }

    @Override // defpackage.y21
    public /* bridge */ /* synthetic */ void c(Object obj, Object obj2, ev1 ev1Var) {
        g((ViewPager2) obj, (RecyclerView$h) obj2, ev1Var);
    }

    public rn$b e(ViewPager2 viewPager2, RecyclerView$h recyclerView$h) {
        viewPager2.getClass();
        recyclerView$h.getClass();
        return new sb5$a(viewPager2);
    }

    public RecyclerView$h f(ViewPager2 viewPager2) {
        viewPager2.getClass();
        return viewPager2.getAdapter();
    }

    public void g(ViewPager2 viewPager2, RecyclerView$h recyclerView$h, ev1 ev1Var) {
        viewPager2.getClass();
        recyclerView$h.getClass();
        ev1Var.getClass();
        recyclerView$h.w(new sb5$b(ev1Var));
    }
}
