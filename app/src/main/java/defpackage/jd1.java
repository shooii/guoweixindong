package defpackage;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$h;
import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class jd1 {
    public static final int a(Context context) {
        context.getClass();
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(j04.a, typedValue, true);
        return typedValue.data;
    }

    public static final boolean b(ViewPager2 viewPager2) {
        RecyclerView$h adapter;
        return (viewPager2 == null || (adapter = viewPager2.getAdapter()) == null || adapter.g() != 0) ? false : true;
    }

    public static final boolean c(ViewPager2 viewPager2) {
        viewPager2.getClass();
        RecyclerView$h adapter = viewPager2.getAdapter();
        return (adapter != null ? adapter.g() : 0) > 0;
    }

    public static final void d(View view, int i) {
        view.getClass();
        view.getLayoutParams().width = i;
        view.requestLayout();
    }
}
