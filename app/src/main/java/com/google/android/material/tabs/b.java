package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView$h;
import androidx.recyclerview.widget.RecyclerView$j;
import androidx.viewpager2.widget.ViewPager2;
import defpackage.uk5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b {
    public final TabLayout a;
    public final ViewPager2 b;
    public final boolean c;
    public final boolean d;
    public final b$b e;
    public RecyclerView$h f;
    public boolean g;
    public b$c h;
    public TabLayout$c i;
    public RecyclerView$j j;

    public b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, boolean z2, b$b b_b) {
        this.a = tabLayout;
        this.b = viewPager2;
        this.c = z;
        this.d = z2;
        this.e = b_b;
    }

    public void a() {
        if (this.g) {
            uk5.a("TabLayoutMediator is already attached");
            return;
        }
        RecyclerView$h adapter = this.b.getAdapter();
        this.f = adapter;
        if (adapter == null) {
            uk5.a("TabLayoutMediator attached before ViewPager2 has an adapter");
            return;
        }
        this.g = true;
        b$c b_c = new b$c(this.a);
        this.h = b_c;
        this.b.g(b_c);
        b$d b_d = new b$d(this.b, this.d);
        this.i = b_d;
        this.a.h(b_d);
        if (this.c) {
            b$a b_a = new b$a(this);
            this.j = b_a;
            this.f.w(b_a);
        }
        b();
        this.a.M(this.b.getCurrentItem(), 0.0f, true);
    }

    public void b() {
        this.a.G();
        RecyclerView$h recyclerView$h = this.f;
        if (recyclerView$h != null) {
            int iG = recyclerView$h.g();
            for (int i = 0; i < iG; i++) {
                TabLayout$e tabLayout$eD = this.a.D();
                this.e.a(tabLayout$eD, i);
                this.a.k(tabLayout$eD, false);
            }
            if (iG > 0) {
                int iMin = Math.min(this.b.getCurrentItem(), this.a.getTabCount() - 1);
                if (iMin != this.a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.a;
                    tabLayout.J(tabLayout.A(iMin));
                }
            }
        }
    }

    public b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, b$b b_b) {
        this(tabLayout, viewPager2, z, true, b_b);
    }

    public b(TabLayout tabLayout, ViewPager2 viewPager2, b$b b_b) {
        this(tabLayout, viewPager2, true, b_b);
    }
}
