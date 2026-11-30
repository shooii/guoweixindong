package com.google.android.material.tabs;

import androidx.viewpager2.widget.ViewPager2$i;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$c extends ViewPager2$i {
    public final WeakReference a;
    public int b;
    public int c;

    public b$c(TabLayout tabLayout) {
        this.a = new WeakReference(tabLayout);
        d();
    }

    public void a(int i) {
        this.b = this.c;
        this.c = i;
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout != null) {
            tabLayout.T(this.c);
        }
    }

    public void b(int i, float f, int i2) {
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout != null) {
            int i3 = this.c;
            tabLayout.N(i, f, i3 != 2 || this.b == 1, (i3 == 2 && this.b == 0) ? false : true);
        }
    }

    public void c(int i) {
        TabLayout tabLayout = (TabLayout) this.a.get();
        if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
            return;
        }
        int i2 = this.c;
        tabLayout.K(tabLayout.A(i), i2 == 0 || (i2 == 2 && this.b == 0));
    }

    public void d() {
        this.c = 0;
        this.b = 0;
    }
}
