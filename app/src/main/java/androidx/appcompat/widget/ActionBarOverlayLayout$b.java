package androidx.appcompat.widget;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionBarOverlayLayout$b implements Runnable {
    public final /* synthetic */ ActionBarOverlayLayout a;

    public ActionBarOverlayLayout$b(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.a = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.u();
        ActionBarOverlayLayout actionBarOverlayLayout = this.a;
        actionBarOverlayLayout.A = actionBarOverlayLayout.d.animate().translationY(BitmapDescriptorFactory.HUE_RED).setListener(this.a.B);
    }
}
