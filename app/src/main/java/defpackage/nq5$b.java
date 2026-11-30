package defpackage;

import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class nq5$b implements AMapLocationListener {
    public final /* synthetic */ nq5 a;

    public nq5$b(nq5 nq5Var) {
        this.a = nq5Var;
    }

    @Override // com.amap.api.location.AMapLocationListener
    public final void onLocationChanged(AMapLocation aMapLocation) {
        if (nq5.h(this.a)) {
            nq5.c(this.a, nq5.a(aMapLocation));
        }
    }
}
