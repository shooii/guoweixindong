package androidx.media3.exoplayer;

import android.media.MediaRouter2$ControllerCallback;
import android.media.MediaRouter2$RoutingController;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f$c$b extends MediaRouter2$ControllerCallback {
    public final /* synthetic */ f$c a;

    public f$c$b(f$c f_c) {
        this.a = f_c;
    }

    public void onControllerUpdated(MediaRouter2$RoutingController mediaRouter2$RoutingController) {
        f$c.i(this.a).g(Boolean.valueOf(f$c.h(f$c.g(this.a))));
    }
}
