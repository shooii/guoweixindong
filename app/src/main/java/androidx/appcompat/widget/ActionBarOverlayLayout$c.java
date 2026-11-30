package androidx.appcompat.widget;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionBarOverlayLayout$c implements Runnable {
    public final /* synthetic */ ActionBarOverlayLayout a;

    public ActionBarOverlayLayout$c(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.a = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.u();
        ActionBarOverlayLayout actionBarOverlayLayout = this.a;
        actionBarOverlayLayout.A = actionBarOverlayLayout.d.animate().translationY(-this.a.d.getHeight()).setListener(this.a.B);
    }
}
