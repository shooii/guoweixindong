package android.support.v4.media.session;

import android.media.session.MediaController$TransportControls;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaControllerCompat$TransportControlsApi24 extends MediaControllerCompat$TransportControlsApi23 {
    public MediaControllerCompat$TransportControlsApi24(MediaController$TransportControls mediaController$TransportControls) {
        super(mediaController$TransportControls);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21, android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepare() {
        this.mControlsFwk.prepare();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21, android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromMediaId(String str, Bundle bundle) {
        this.mControlsFwk.prepareFromMediaId(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21, android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromSearch(String str, Bundle bundle) {
        this.mControlsFwk.prepareFromSearch(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControlsApi21, android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromUri(Uri uri, Bundle bundle) {
        this.mControlsFwk.prepareFromUri(uri, bundle);
    }
}
