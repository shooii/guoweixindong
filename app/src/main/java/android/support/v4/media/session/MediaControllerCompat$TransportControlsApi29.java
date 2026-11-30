package android.support.v4.media.session;

import android.media.session.MediaController$TransportControls;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaControllerCompat$TransportControlsApi29 extends MediaControllerCompat$TransportControlsApi24 {
    public MediaControllerCompat$TransportControlsApi29(MediaController$TransportControls mediaController$TransportControls) {
        super(mediaController$TransportControls);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21, android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setPlaybackSpeed(float f) {
        if (f != BitmapDescriptorFactory.HUE_RED) {
            this.mControlsFwk.setPlaybackSpeed(f);
        } else {
            xm5.a("speed must not be zero");
        }
    }
}
