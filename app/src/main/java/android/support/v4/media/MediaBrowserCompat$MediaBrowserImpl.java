package android.support.v4.media;

import android.content.ComponentName;
import android.os.Bundle;
import android.support.v4.media.session.MediaSessionCompat$Token;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface MediaBrowserCompat$MediaBrowserImpl {
    void connect();

    void disconnect();

    Bundle getExtras();

    void getItem(String str, MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback);

    Bundle getNotifyChildrenChangedOptions();

    String getRoot();

    ComponentName getServiceComponent();

    MediaSessionCompat$Token getSessionToken();

    boolean isConnected();

    void search(String str, Bundle bundle, MediaBrowserCompat$SearchCallback mediaBrowserCompat$SearchCallback);

    void sendCustomAction(String str, Bundle bundle, MediaBrowserCompat$CustomActionCallback mediaBrowserCompat$CustomActionCallback);

    void subscribe(String str, Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback);

    void unsubscribe(String str, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback);
}
