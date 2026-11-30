package android.support.v4.media;

import android.media.browse.MediaBrowser$SubscriptionCallback;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class MediaBrowserCompat$SubscriptionCallback {
    WeakReference<MediaBrowserCompat$Subscription> mSubscriptionRef;
    final IBinder mToken = new Binder();
    final MediaBrowser$SubscriptionCallback mSubscriptionCallbackFwk = new MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi26(this);

    public void setSubscription(MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription) {
        this.mSubscriptionRef = new WeakReference<>(mediaBrowserCompat$Subscription);
    }

    public void onChildrenLoaded(String str, List<MediaBrowserCompat$MediaItem> list, Bundle bundle) {
    }

    public void onError(String str, Bundle bundle) {
    }

    public void onError(String str) {
    }

    public void onChildrenLoaded(String str, List<MediaBrowserCompat$MediaItem> list) {
    }
}
