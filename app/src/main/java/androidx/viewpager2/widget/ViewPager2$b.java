package androidx.viewpager2.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$b extends ViewPager2$i {
    public final /* synthetic */ ViewPager2 a;

    public ViewPager2$b(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void a(int i) {
        if (i == 0) {
            this.a.o();
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void c(int i) {
        ViewPager2 viewPager2 = this.a;
        if (viewPager2.d != i) {
            viewPager2.d = i;
            viewPager2.t.q();
        }
    }
}
