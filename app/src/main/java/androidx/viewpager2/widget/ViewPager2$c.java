package androidx.viewpager2.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$c extends ViewPager2$i {
    public final /* synthetic */ ViewPager2 a;

    public ViewPager2$c(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void c(int i) {
        this.a.clearFocus();
        if (this.a.hasFocus()) {
            this.a.j.requestFocus(2);
        }
    }
}
