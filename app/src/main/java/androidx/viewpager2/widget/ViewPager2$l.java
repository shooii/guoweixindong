package androidx.viewpager2.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView$p;
import androidx.recyclerview.widget.k;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$l extends k {
    public final /* synthetic */ ViewPager2 f;

    public ViewPager2$l(ViewPager2 viewPager2) {
        this.f = viewPager2;
    }

    @Override // androidx.recyclerview.widget.k, androidx.recyclerview.widget.o
    public View f(RecyclerView$p recyclerView$p) {
        if (this.f.c()) {
            return null;
        }
        return super.f(recyclerView$p);
    }
}
