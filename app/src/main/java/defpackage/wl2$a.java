package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wl2$a implements Runnable {
    public final /* synthetic */ wl2 a;

    public wl2$a(wl2 wl2Var) {
        this.a = wl2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewT = this.a.t();
        if (viewT == null || viewT.getWindowToken() == null) {
            return;
        }
        this.a.m();
    }
}
