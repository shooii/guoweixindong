package android.support.v4.media;

import android.media.browse.MediaBrowser$MediaItem;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi26 extends MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi21 {
    final /* synthetic */ MediaBrowserCompat$SubscriptionCallback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi26(MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        super(mediaBrowserCompat$SubscriptionCallback);
        this.this$0 = mediaBrowserCompat$SubscriptionCallback;
    }

    @Override // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onChildrenLoaded(String str, List<MediaBrowser$MediaItem> list, Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        this.this$0.onChildrenLoaded(str, MediaBrowserCompat$MediaItem.fromMediaItemList(list), bundle);
    }

    @Override // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onError(String str, Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        this.this$0.onError(str, bundle);
    }
}
