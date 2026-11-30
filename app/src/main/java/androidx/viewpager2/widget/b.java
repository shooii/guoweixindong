package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.hw3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b implements ViewPager2$k {
    public final int a;

    public b(int i) {
        hw3.e(i, "Margin must be non-negative");
        this.a = i;
    }

    @Override // androidx.viewpager2.widget.ViewPager2$k
    public void a(View view, float f) {
        ViewPager2 viewPager2B = b(view);
        float f2 = this.a * f;
        if (viewPager2B.getOrientation() != 0) {
            view.setTranslationY(f2);
            return;
        }
        if (viewPager2B.d()) {
            f2 = -f2;
        }
        view.setTranslationX(f2);
    }

    public final ViewPager2 b(View view) {
        ViewParent parent = view.getParent();
        ViewParent parent2 = parent.getParent();
        if ((parent instanceof RecyclerView) && (parent2 instanceof ViewPager2)) {
            return (ViewPager2) parent2;
        }
        uk5.a("Expected the page view to be managed by a ViewPager2 instance.");
        return null;
    }
}
