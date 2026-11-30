package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c extends ViewPager2$i {
    public final LinearLayoutManager a;
    public ViewPager2$k b;

    public c(LinearLayoutManager linearLayoutManager) {
        this.a = linearLayoutManager;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void b(int i, float f, int i2) {
        if (this.b == null) {
            return;
        }
        float f2 = -f;
        for (int i3 = 0; i3 < this.a.J(); i3++) {
            View viewI = this.a.I(i3);
            if (viewI == null) {
                uk5.a(String.format(Locale.US, "LayoutManager returned a null child at pos %d/%d while transforming pages", Integer.valueOf(i3), Integer.valueOf(this.a.J())));
                return;
            }
            this.b.a(viewI, (this.a.h0(viewI) - i) + f2);
        }
    }

    public ViewPager2$k d() {
        return this.b;
    }

    public void e(ViewPager2$k viewPager2$k) {
        this.b = viewPager2$k;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void a(int i) {
    }

    @Override // androidx.viewpager2.widget.ViewPager2$i
    public void c(int i) {
    }
}
