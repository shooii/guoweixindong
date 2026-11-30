package defpackage;

import android.view.ViewParent;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class js1$a implements Runnable {
    public final /* synthetic */ js1 a;

    public js1$a(js1 js1Var) {
        this.a = js1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ViewParent parent = this.a.d.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }
}
