package defpackage;

import android.os.Bundle;
import com.amap.api.location.AMapLocation;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vp5 {
    public static void a(AMapLocation aMapLocation) {
        if (aMapLocation == null) {
            return;
        }
        Bundle extras = aMapLocation.getExtras();
        if (extras == null) {
            Bundle bundle = new Bundle();
            bundle.putInt("realLocationType", aMapLocation.getLocationType());
            aMapLocation.setExtras(bundle);
        } else {
            if (extras.containsKey("realLocationType")) {
                return;
            }
            extras.putInt("realLocationType", aMapLocation.getLocationType());
        }
    }
}
