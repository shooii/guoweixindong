package android.support.v4.media;

import android.media.browse.MediaBrowser$ItemCallback;
import android.media.browse.MediaBrowser$MediaItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$ItemCallback$ItemCallbackApi23 extends MediaBrowser$ItemCallback {
    final /* synthetic */ MediaBrowserCompat$ItemCallback this$0;

    public MediaBrowserCompat$ItemCallback$ItemCallbackApi23(MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback) {
        this.this$0 = mediaBrowserCompat$ItemCallback;
    }

    @Override // android.media.browse.MediaBrowser$ItemCallback
    public void onError(String str) {
        this.this$0.onError(str);
    }

    @Override // android.media.browse.MediaBrowser$ItemCallback
    public void onItemLoaded(MediaBrowser$MediaItem mediaBrowser$MediaItem) {
        this.this$0.onItemLoaded(MediaBrowserCompat$MediaItem.fromMediaItem(mediaBrowser$MediaItem));
    }
}
