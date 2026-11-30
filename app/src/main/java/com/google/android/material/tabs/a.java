package com.google.android.material.tabs;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a {
    public static RectF a(TabLayout tabLayout, View view) {
        if (view == null) {
            return new RectF();
        }
        return (tabLayout.C() || !(view instanceof TabLayout$f)) ? new RectF(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) : b((TabLayout$f) view, 24);
    }

    public static RectF b(TabLayout$f tabLayout$f, int i) {
        int contentWidth = tabLayout$f.getContentWidth();
        int contentHeight = tabLayout$f.getContentHeight();
        int iA = (int) lc5.a(tabLayout$f.getContext(), i);
        if (contentWidth < iA) {
            contentWidth = iA;
        }
        int left = (tabLayout$f.getLeft() + tabLayout$f.getRight()) / 2;
        int top = (tabLayout$f.getTop() + tabLayout$f.getBottom()) / 2;
        int i2 = contentWidth / 2;
        return new RectF(left - i2, top - (contentHeight / 2), i2 + left, top + (left / 2));
    }

    public void c(TabLayout tabLayout, View view, Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        drawable.setBounds((int) rectFA.left, drawable.getBounds().top, (int) rectFA.right, drawable.getBounds().bottom);
    }

    public void d(TabLayout tabLayout, View view, View view2, float f, Drawable drawable) {
        RectF rectFA = a(tabLayout, view);
        RectF rectFA2 = a(tabLayout, view2);
        drawable.setBounds(ga.c((int) rectFA.left, (int) rectFA2.left, f), drawable.getBounds().top, ga.c((int) rectFA.right, (int) rectFA2.right, f), drawable.getBounds().bottom);
    }
}
