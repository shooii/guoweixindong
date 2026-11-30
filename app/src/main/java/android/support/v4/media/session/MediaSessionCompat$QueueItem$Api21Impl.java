package android.support.v4.media.session;

import android.media.MediaDescription;
import android.media.session.MediaSession$QueueItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$QueueItem$Api21Impl {
    private MediaSessionCompat$QueueItem$Api21Impl() {
    }

    public static MediaSession$QueueItem createQueueItem(MediaDescription mediaDescription, long j) {
        return new MediaSession$QueueItem(mediaDescription, j);
    }

    public static MediaDescription getDescription(MediaSession$QueueItem mediaSession$QueueItem) {
        return mediaSession$QueueItem.getDescription();
    }

    public static long getQueueId(MediaSession$QueueItem mediaSession$QueueItem) {
        return mediaSession$QueueItem.getQueueId();
    }
}
