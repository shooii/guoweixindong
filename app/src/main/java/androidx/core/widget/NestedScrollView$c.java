package androidx.core.widget;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.v11;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class NestedScrollView$c implements v11 {
    public final /* synthetic */ NestedScrollView a;

    public NestedScrollView$c(NestedScrollView nestedScrollView) {
        this.a = nestedScrollView;
    }

    @Override // defpackage.v11
    public boolean a(float f) {
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return false;
        }
        c();
        this.a.v((int) f);
        return true;
    }

    @Override // defpackage.v11
    public float b() {
        return -this.a.getVerticalScrollFactorCompat();
    }

    @Override // defpackage.v11
    public void c() {
        NestedScrollView.b(this.a).abortAnimation();
    }
}
