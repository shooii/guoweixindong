package defpackage;

import android.widget.AbsListView;
import android.widget.AbsListView$OnScrollListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2$g implements AbsListView$OnScrollListener {
    public final /* synthetic */ wl2 a;

    public wl2$g(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // android.widget.AbsListView$OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i) {
        if (i != 1 || this.a.A() || this.a.F.getContentView() == null) {
            return;
        }
        wl2 wl2Var = this.a;
        wl2Var.B.removeCallbacks(wl2Var.w);
        this.a.w.run();
    }

    @Override // android.widget.AbsListView$OnScrollListener
    public void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
