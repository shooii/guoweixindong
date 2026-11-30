package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dh5$a extends bc5 {
    public final /* synthetic */ dh5 a;

    public dh5$a(dh5 dh5Var) {
        this.a = dh5Var;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        View view2;
        dh5 dh5Var = this.a;
        if (dh5Var.s && (view2 = dh5Var.h) != null) {
            view2.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            this.a.e.setTranslationY(BitmapDescriptorFactory.HUE_RED);
        }
        this.a.e.setVisibility(8);
        this.a.e.setTransitioning(false);
        dh5 dh5Var2 = this.a;
        dh5Var2.x = null;
        dh5Var2.w();
        ActionBarOverlayLayout actionBarOverlayLayout = this.a.d;
        if (actionBarOverlayLayout != null) {
            va5.a0(actionBarOverlayLayout);
        }
    }
}
