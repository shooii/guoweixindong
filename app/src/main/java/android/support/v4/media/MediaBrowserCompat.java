package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaBrowserCompat {
    public static final String CUSTOM_ACTION_DOWNLOAD = "android.support.v4.media.action.DOWNLOAD";
    public static final String CUSTOM_ACTION_REMOVE_DOWNLOADED_FILE = "android.support.v4.media.action.REMOVE_DOWNLOADED_FILE";
    public static final String EXTRA_DOWNLOAD_PROGRESS = "android.media.browse.extra.DOWNLOAD_PROGRESS";
    public static final String EXTRA_MEDIA_ID = "android.media.browse.extra.MEDIA_ID";
    public static final String EXTRA_PAGE = "android.media.browse.extra.PAGE";
    public static final String EXTRA_PAGE_SIZE = "android.media.browse.extra.PAGE_SIZE";
    private final MediaBrowserCompat$MediaBrowserImpl mImpl;
    static final String TAG = "MediaBrowserCompat";
    static final boolean DEBUG = Log.isLoggable(TAG, 3);

    public MediaBrowserCompat(Context context, ComponentName componentName, MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback, Bundle bundle) {
        this.mImpl = new MediaBrowserCompat$MediaBrowserImplApi26(context, componentName, mediaBrowserCompat$ConnectionCallback, bundle);
    }

    public void connect() {
        this.mImpl.connect();
    }

    public void disconnect() {
        this.mImpl.disconnect();
    }

    public Bundle getExtras() {
        return this.mImpl.getExtras();
    }

    public void getItem(String str, MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback) {
        this.mImpl.getItem(str, mediaBrowserCompat$ItemCallback);
    }

    public Bundle getNotifyChildrenChangedOptions() {
        return this.mImpl.getNotifyChildrenChangedOptions();
    }

    public String getRoot() {
        return this.mImpl.getRoot();
    }

    public ComponentName getServiceComponent() {
        return this.mImpl.getServiceComponent();
    }

    public MediaSessionCompat$Token getSessionToken() {
        return this.mImpl.getSessionToken();
    }

    public boolean isConnected() {
        return this.mImpl.isConnected();
    }

    public void search(String str, Bundle bundle, MediaBrowserCompat$SearchCallback mediaBrowserCompat$SearchCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("query cannot be empty");
        } else if (mediaBrowserCompat$SearchCallback != null) {
            this.mImpl.search(str, bundle, mediaBrowserCompat$SearchCallback);
        } else {
            xm5.a("callback cannot be null");
        }
    }

    public void sendCustomAction(String str, Bundle bundle, MediaBrowserCompat$CustomActionCallback mediaBrowserCompat$CustomActionCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("action cannot be empty");
        } else {
            this.mImpl.sendCustomAction(str, bundle, mediaBrowserCompat$CustomActionCallback);
        }
    }

    public void subscribe(String str, Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("parentId is empty");
            return;
        }
        if (mediaBrowserCompat$SubscriptionCallback == null) {
            xm5.a("callback is null");
        } else if (bundle != null) {
            this.mImpl.subscribe(str, bundle, mediaBrowserCompat$SubscriptionCallback);
        } else {
            xm5.a("options are null");
        }
    }

    public void unsubscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("parentId is empty");
        } else if (mediaBrowserCompat$SubscriptionCallback != null) {
            this.mImpl.unsubscribe(str, mediaBrowserCompat$SubscriptionCallback);
        } else {
            xm5.a("callback is null");
        }
    }

    public void unsubscribe(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mImpl.unsubscribe(str, null);
        } else {
            xm5.a("parentId is empty");
        }
    }

    public void subscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        if (TextUtils.isEmpty(str)) {
            xm5.a("parentId is empty");
        } else if (mediaBrowserCompat$SubscriptionCallback != null) {
            this.mImpl.subscribe(str, null, mediaBrowserCompat$SubscriptionCallback);
        } else {
            xm5.a("callback is null");
        }
    }
}
