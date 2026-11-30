package androidx.viewpager2.widget;

import defpackage.f2;
import defpackage.f2$a;
import defpackage.mq5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$f extends ViewPager2$e {
    public final /* synthetic */ ViewPager2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewPager2$f(ViewPager2 viewPager2) {
        super(viewPager2, null);
        this.b = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean b(int i) {
        return (i == 8192 || i == 4096) && !this.b.e();
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean d() {
        return true;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public void j(f2 f2Var) {
        if (this.b.e()) {
            return;
        }
        f2Var.P(f2$a.r);
        f2Var.P(f2$a.q);
        f2Var.Y(false);
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public boolean k(int i) {
        if (b(i)) {
            return false;
        }
        mq5.a();
        return false;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$e
    public CharSequence n() {
        if (d()) {
            return "androidx.viewpager.widget.ViewPager";
        }
        mq5.a();
        return null;
    }
}
