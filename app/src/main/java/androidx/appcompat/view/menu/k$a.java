package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver$OnGlobalLayoutListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class k$a implements ViewTreeObserver$OnGlobalLayoutListener {
    public final /* synthetic */ k a;

    public k$a(k kVar) {
        this.a = kVar;
    }

    @Override // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (!this.a.a() || this.a.i.B()) {
            return;
        }
        View view = this.a.n;
        if (view == null || !view.isShown()) {
            this.a.dismiss();
        } else {
            this.a.i.m();
        }
    }
}
