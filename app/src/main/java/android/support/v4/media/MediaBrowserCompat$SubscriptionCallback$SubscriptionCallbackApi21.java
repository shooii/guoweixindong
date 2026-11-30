package android.support.v4.media;

import android.media.browse.MediaBrowser$MediaItem;
import android.media.browse.MediaBrowser$SubscriptionCallback;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi21 extends MediaBrowser$SubscriptionCallback {
    final /* synthetic */ MediaBrowserCompat$SubscriptionCallback this$0;

    public MediaBrowserCompat$SubscriptionCallback$SubscriptionCallbackApi21(MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        this.this$0 = mediaBrowserCompat$SubscriptionCallback;
    }

    public List<MediaBrowserCompat$MediaItem> applyOptions(List<MediaBrowserCompat$MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i2 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i == -1 && i2 == -1) {
            return list;
        }
        int i3 = i2 * i;
        int size = i3 + i2;
        if (i < 0 || i2 < 1 || i3 >= list.size()) {
            return Collections.EMPTY_LIST;
        }
        if (size > list.size()) {
            size = list.size();
        }
        return list.subList(i3, size);
    }

    @Override // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onChildrenLoaded(String str, List<MediaBrowser$MediaItem> list) {
        WeakReference<MediaBrowserCompat$Subscription> weakReference = this.this$0.mSubscriptionRef;
        MediaBrowserCompat$Subscription mediaBrowserCompat$Subscription = weakReference == null ? null : weakReference.get();
        if (mediaBrowserCompat$Subscription == null) {
            this.this$0.onChildrenLoaded(str, MediaBrowserCompat$MediaItem.fromMediaItemList(list));
            return;
        }
        List<MediaBrowserCompat$MediaItem> listFromMediaItemList = MediaBrowserCompat$MediaItem.fromMediaItemList(list);
        List<MediaBrowserCompat$SubscriptionCallback> callbacks = mediaBrowserCompat$Subscription.getCallbacks();
        List<Bundle> optionsList = mediaBrowserCompat$Subscription.getOptionsList();
        for (int i = 0; i < callbacks.size(); i++) {
            Bundle bundle = optionsList.get(i);
            MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback = this.this$0;
            if (bundle == null) {
                mediaBrowserCompat$SubscriptionCallback.onChildrenLoaded(str, listFromMediaItemList);
            } else {
                mediaBrowserCompat$SubscriptionCallback.onChildrenLoaded(str, applyOptions(listFromMediaItemList, bundle), bundle);
            }
        }
    }

    @Override // android.media.browse.MediaBrowser$SubscriptionCallback
    public void onError(String str) {
        this.this$0.onError(str);
    }
}
