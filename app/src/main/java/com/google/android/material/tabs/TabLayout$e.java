package com.google.android.material.tabs;

import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.xm5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TabLayout$e {
    public Object a;
    public Drawable b;
    public CharSequence c;
    public CharSequence d;
    public View f;
    public TabLayout h;
    public TabLayout$f i;
    public int e = -1;
    public int g = 1;
    public int j = -1;

    public static /* synthetic */ int a(TabLayout$e tabLayout$e) {
        return tabLayout$e.j;
    }

    public static /* synthetic */ int b(TabLayout$e tabLayout$e) {
        return tabLayout$e.g;
    }

    public static /* synthetic */ CharSequence c(TabLayout$e tabLayout$e) {
        return tabLayout$e.d;
    }

    public static /* synthetic */ CharSequence d(TabLayout$e tabLayout$e) {
        return tabLayout$e.c;
    }

    public View e() {
        return this.f;
    }

    public Drawable f() {
        return this.b;
    }

    public int g() {
        return this.e;
    }

    public int h() {
        return this.g;
    }

    public CharSequence i() {
        return this.c;
    }

    public boolean j() {
        TabLayout tabLayout = this.h;
        if (tabLayout != null) {
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.e;
        }
        xm5.a("Tab not attached to a TabLayout");
        return false;
    }

    public void k() {
        this.h = null;
        this.i = null;
        this.a = null;
        this.b = null;
        this.j = -1;
        this.c = null;
        this.d = null;
        this.e = -1;
        this.f = null;
    }

    public void l() {
        TabLayout tabLayout = this.h;
        if (tabLayout != null) {
            tabLayout.J(this);
        } else {
            xm5.a("Tab not attached to a TabLayout");
        }
    }

    public TabLayout$e m(View view) {
        this.f = view;
        o();
        return this;
    }

    public void n(int i) {
        this.e = i;
    }

    public void o() {
        TabLayout$f tabLayout$f = this.i;
        if (tabLayout$f != null) {
            tabLayout$f.r();
        }
    }
}
