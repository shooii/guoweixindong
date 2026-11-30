package android.support.v4.media.session;

import android.media.session.PlaybackState;
import android.media.session.PlaybackState$Builder;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PlaybackStateCompat$Api22Impl {
    private PlaybackStateCompat$Api22Impl() {
    }

    public static Bundle getExtras(PlaybackState playbackState) {
        return playbackState.getExtras();
    }

    public static void setExtras(PlaybackState$Builder playbackState$Builder, Bundle bundle) {
        playbackState$Builder.setExtras(bundle);
    }
}
