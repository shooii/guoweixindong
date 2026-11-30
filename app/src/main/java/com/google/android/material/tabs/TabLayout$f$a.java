package com.google.android.material.tabs;

import android.view.View;
import android.view.View$OnLayoutChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TabLayout$f$a implements View$OnLayoutChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ TabLayout$f b;

    public TabLayout$f$a(TabLayout$f tabLayout$f, View view) {
        this.b = tabLayout$f;
        this.a = view;
    }

    @Override // android.view.View$OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (this.a.getVisibility() == 0) {
            TabLayout$f.a(this.b, this.a);
        }
    }
}
