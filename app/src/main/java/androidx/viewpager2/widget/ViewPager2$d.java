package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup$MarginLayoutParams;
import androidx.recyclerview.widget.RecyclerView$q;
import androidx.recyclerview.widget.RecyclerView$r;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$d implements RecyclerView$r {
    public final /* synthetic */ ViewPager2 a;

    public ViewPager2$d(ViewPager2 viewPager2) {
        this.a = viewPager2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView$r
    public void b(View view) {
        RecyclerView$q recyclerView$q = (RecyclerView$q) view.getLayoutParams();
        if (((ViewGroup$MarginLayoutParams) recyclerView$q).width == -1 && ((ViewGroup$MarginLayoutParams) recyclerView$q).height == -1) {
            return;
        }
        uk5.a("Pages must fill the whole ViewPager2 (use match_parent)");
    }

    @Override // androidx.recyclerview.widget.RecyclerView$r
    public void a(View view) {
    }
}
