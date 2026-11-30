package androidx.viewpager2.widget;

import android.view.View;
import defpackage.i2;
import defpackage.i2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ViewPager2$j$a implements i2 {
    public final /* synthetic */ ViewPager2$j a;

    public ViewPager2$j$a(ViewPager2$j viewPager2$j) {
        this.a = viewPager2$j;
    }

    @Override // defpackage.i2
    public boolean a(View view, i2$a i2_a) {
        this.a.v(((ViewPager2) view).getCurrentItem() + 1);
        return true;
    }
}
