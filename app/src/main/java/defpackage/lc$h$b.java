package defpackage;

import android.view.ViewTreeObserver$OnGlobalLayoutListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$h$b implements ViewTreeObserver$OnGlobalLayoutListener {
    public final /* synthetic */ lc$h a;

    public lc$h$b(lc$h lc_h) {
        this.a = lc_h;
    }

    @Override // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        lc$h lc_h = this.a;
        boolean zV = lc_h.V(lc_h.K);
        lc$h lc_h2 = this.a;
        if (!zV) {
            lc_h2.dismiss();
        } else {
            lc_h2.T();
            lc$h.S(this.a);
        }
    }
}
