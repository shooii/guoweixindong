package android.support.v4.media;

import android.media.MediaDescription;
import android.media.MediaDescription$Builder;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaDescriptionCompat$Api23Impl {
    private MediaDescriptionCompat$Api23Impl() {
    }

    public static Uri getMediaUri(MediaDescription mediaDescription) {
        return mediaDescription.getMediaUri();
    }

    public static void setMediaUri(MediaDescription$Builder mediaDescription$Builder, Uri uri) {
        mediaDescription$Builder.setMediaUri(uri);
    }
}
