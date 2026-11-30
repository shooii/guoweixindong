package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$c implements Runnable {
    public a$e a;
    public final /* synthetic */ a b;

    public a$c(a aVar, a$e a_e) {
        this.b = aVar;
        this.a = a_e;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (a.v(this.b) != null) {
            a.w(this.b).d();
        }
        View view = (View) a.x(this.b);
        if (view != null && view.getWindowToken() != null && this.a.m()) {
            this.b.y = this.a;
        }
        this.b.A = null;
    }
}
