package defpackage;

import android.util.Log;
import android.view.ViewTreeObserver$OnPreDrawListener;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ec5$a$a implements ViewTreeObserver$OnPreDrawListener {
    public final WeakReference a;

    public ec5$a$a(ec5$a ec5_a) {
        this.a = new WeakReference(ec5_a);
    }

    @Override // android.view.ViewTreeObserver$OnPreDrawListener
    public boolean onPreDraw() {
        if (Log.isLoggable("ViewTarget", 2)) {
            Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
        }
        ec5$a ec5_a = (ec5$a) this.a.get();
        if (ec5_a == null) {
            return true;
        }
        ec5_a.a();
        return true;
    }
}
