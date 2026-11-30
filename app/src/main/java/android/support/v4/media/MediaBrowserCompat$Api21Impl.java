package android.support.v4.media;

import android.media.MediaDescription;
import android.media.browse.MediaBrowser$MediaItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$Api21Impl {
    private MediaBrowserCompat$Api21Impl() {
    }

    public static MediaDescription getDescription(MediaBrowser$MediaItem mediaBrowser$MediaItem) {
        return mediaBrowser$MediaItem.getDescription();
    }

    public static int getFlags(MediaBrowser$MediaItem mediaBrowser$MediaItem) {
        return mediaBrowser$MediaItem.getFlags();
    }
}
