package androidx.appcompat.view.menu;

import android.view.View;
import android.view.ViewTreeObserver$OnGlobalLayoutListener;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a implements ViewTreeObserver$OnGlobalLayoutListener {
    public final /* synthetic */ b a;

    public b$a(b bVar) {
        this.a = bVar;
    }

    @Override // android.view.ViewTreeObserver$OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (!this.a.a() || this.a.i.size() <= 0 || ((b$d) this.a.i.get(0)).a.B()) {
            return;
        }
        View view = this.a.p;
        if (view == null || !view.isShown()) {
            this.a.dismiss();
            return;
        }
        Iterator it = this.a.i.iterator();
        while (it.hasNext()) {
            ((b$d) it.next()).a.m();
        }
    }
}
