package com.google.android.material.tabs;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$d implements TabLayout$c {
    public final ViewPager2 a;
    public final boolean b;

    public b$d(ViewPager2 viewPager2, boolean z) {
        this.a = viewPager2;
        this.b = z;
    }

    @Override // com.google.android.material.tabs.TabLayout$b
    public void a(TabLayout$e tabLayout$e) {
        this.a.j(tabLayout$e.g(), this.b);
    }

    @Override // com.google.android.material.tabs.TabLayout$b
    public void b(TabLayout$e tabLayout$e) {
    }

    @Override // com.google.android.material.tabs.TabLayout$b
    public void c(TabLayout$e tabLayout$e) {
    }
}
