package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplApi26 extends MediaBrowserCompat$MediaBrowserImplApi23 {
    public MediaBrowserCompat$MediaBrowserImplApi26(Context context, ComponentName componentName, MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback, Bundle bundle) {
        super(context, componentName, mediaBrowserCompat$ConnectionCallback, bundle);
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void subscribe(String str, Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        if (this.mServiceBinderWrapper != null && this.mServiceVersion >= 2) {
            super.subscribe(str, bundle, mediaBrowserCompat$SubscriptionCallback);
            return;
        }
        MediaBrowser mediaBrowser = this.mBrowserFwk;
        if (bundle == null) {
            mediaBrowser.subscribe(str, mediaBrowserCompat$SubscriptionCallback.mSubscriptionCallbackFwk);
        } else {
            mediaBrowser.subscribe(str, bundle, mediaBrowserCompat$SubscriptionCallback.mSubscriptionCallbackFwk);
        }
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void unsubscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        if (this.mServiceBinderWrapper != null && this.mServiceVersion >= 2) {
            super.unsubscribe(str, mediaBrowserCompat$SubscriptionCallback);
            return;
        }
        MediaBrowser mediaBrowser = this.mBrowserFwk;
        if (mediaBrowserCompat$SubscriptionCallback == null) {
            mediaBrowser.unsubscribe(str);
        } else {
            mediaBrowser.unsubscribe(str, mediaBrowserCompat$SubscriptionCallback.mSubscriptionCallbackFwk);
        }
    }
}
