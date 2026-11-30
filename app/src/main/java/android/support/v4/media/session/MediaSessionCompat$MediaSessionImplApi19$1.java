package android.support.v4.media.session;

import android.media.Rating;
import android.media.RemoteControlClient$OnMetadataUpdateListener;
import android.support.v4.media.RatingCompat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi19$1 implements RemoteControlClient$OnMetadataUpdateListener {
    final /* synthetic */ MediaSessionCompat$MediaSessionImplApi19 this$0;

    public MediaSessionCompat$MediaSessionImplApi19$1(MediaSessionCompat$MediaSessionImplApi19 mediaSessionCompat$MediaSessionImplApi19) {
        this.this$0 = mediaSessionCompat$MediaSessionImplApi19;
    }

    @Override // android.media.RemoteControlClient$OnMetadataUpdateListener
    public void onMetadataUpdate(int i, Object obj) {
        if (i == 268435457 && (obj instanceof Rating)) {
            this.this$0.postToHandler(19, -1, -1, RatingCompat.fromRating(obj), null);
        }
    }
}
