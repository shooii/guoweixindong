package android.support.v4.media.session;

import android.media.RemoteControlClient$OnPlaybackPositionUpdateListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi18$1 implements RemoteControlClient$OnPlaybackPositionUpdateListener {
    final /* synthetic */ MediaSessionCompat$MediaSessionImplApi18 this$0;

    public MediaSessionCompat$MediaSessionImplApi18$1(MediaSessionCompat$MediaSessionImplApi18 mediaSessionCompat$MediaSessionImplApi18) {
        this.this$0 = mediaSessionCompat$MediaSessionImplApi18;
    }

    @Override // android.media.RemoteControlClient$OnPlaybackPositionUpdateListener
    public void onPlaybackPositionUpdate(long j) {
        this.this$0.postToHandler(18, -1, -1, Long.valueOf(j), null);
    }
}
