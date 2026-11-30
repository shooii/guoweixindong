package defpackage;

import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class q95$b {
    public static void a(Surface surface, float f) {
        try {
            surface.setFrameRate(f, f == BitmapDescriptorFactory.HUE_RED ? 0 : 1);
        } catch (IllegalStateException e) {
            nn2.d("VideoFrameReleaseHelper", "Failed to call Surface.setFrameRate", e);
        }
    }
}
