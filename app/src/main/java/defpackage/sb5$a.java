package defpackage;

import androidx.recyclerview.widget.RecyclerView$h;
import androidx.viewpager2.widget.ViewPager2;
import androidx.viewpager2.widget.ViewPager2$i;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sb5$a implements rn$b {
    public ViewPager2$i a;
    public final /* synthetic */ ViewPager2 b;

    public sb5$a(ViewPager2 viewPager2) {
        this.b = viewPager2;
    }

    @Override // defpackage.rn$b
    public void a(int i, boolean z) {
        this.b.j(i, z);
    }

    @Override // defpackage.rn$b
    public int b() {
        return this.b.getCurrentItem();
    }

    @Override // defpackage.rn$b
    public boolean c() {
        return jd1.c(this.b);
    }

    @Override // defpackage.rn$b
    public void d(cm3 cm3Var) {
        cm3Var.getClass();
        sb5$a$a sb5_a_a = new sb5$a$a(cm3Var);
        this.a = sb5_a_a;
        this.b.g(sb5_a_a);
    }

    @Override // defpackage.rn$b
    public void e() {
        ViewPager2$i viewPager2$i = this.a;
        if (viewPager2$i != null) {
            this.b.n(viewPager2$i);
        }
    }

    @Override // defpackage.rn$b
    public int getCount() {
        RecyclerView$h adapter = this.b.getAdapter();
        if (adapter != null) {
            return adapter.g();
        }
        return 0;
    }

    @Override // defpackage.rn$b
    public boolean isEmpty() {
        return jd1.b(this.b);
    }
}
