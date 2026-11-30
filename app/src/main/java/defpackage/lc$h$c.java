package defpackage;

import android.view.ViewTreeObserver;
import android.view.ViewTreeObserver$OnGlobalLayoutListener;
import android.widget.PopupWindow$OnDismissListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$h$c implements PopupWindow$OnDismissListener {
    public final /* synthetic */ ViewTreeObserver$OnGlobalLayoutListener a;
    public final /* synthetic */ lc$h b;

    public lc$h$c(lc$h lc_h, ViewTreeObserver$OnGlobalLayoutListener viewTreeObserver$OnGlobalLayoutListener) {
        this.b = lc_h;
        this.a = viewTreeObserver$OnGlobalLayoutListener;
    }

    @Override // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        ViewTreeObserver viewTreeObserver = this.b.K.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.a);
        }
    }
}
