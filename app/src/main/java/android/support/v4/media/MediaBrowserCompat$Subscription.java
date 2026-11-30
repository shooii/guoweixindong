package android.support.v4.media;

import android.os.Bundle;
import defpackage.gt2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$Subscription {
    private final List<MediaBrowserCompat$SubscriptionCallback> mCallbacks = new ArrayList();
    private final List<Bundle> mOptionsList = new ArrayList();

    public MediaBrowserCompat$SubscriptionCallback getCallback(Bundle bundle) {
        for (int i = 0; i < this.mOptionsList.size(); i++) {
            if (gt2.a(this.mOptionsList.get(i), bundle)) {
                return this.mCallbacks.get(i);
            }
        }
        return null;
    }

    public List<MediaBrowserCompat$SubscriptionCallback> getCallbacks() {
        return this.mCallbacks;
    }

    public List<Bundle> getOptionsList() {
        return this.mOptionsList;
    }

    public boolean isEmpty() {
        return this.mCallbacks.isEmpty();
    }

    public void putCallback(Bundle bundle, MediaBrowserCompat$SubscriptionCallback mediaBrowserCompat$SubscriptionCallback) {
        for (int i = 0; i < this.mOptionsList.size(); i++) {
            if (gt2.a(this.mOptionsList.get(i), bundle)) {
                this.mCallbacks.set(i, mediaBrowserCompat$SubscriptionCallback);
                return;
            }
        }
        this.mCallbacks.add(mediaBrowserCompat$SubscriptionCallback);
        this.mOptionsList.add(bundle);
    }
}
