package android.support.v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplApi23 extends MediaBrowserCompat$MediaBrowserImplApi21 {
    public MediaBrowserCompat$MediaBrowserImplApi23(Context context, ComponentName componentName, MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback, Bundle bundle) {
        super(context, componentName, mediaBrowserCompat$ConnectionCallback, bundle);
    }

    @Override // android.support.v4.media.MediaBrowserCompat$MediaBrowserImplApi21, android.support.v4.media.MediaBrowserCompat$MediaBrowserImpl
    public void getItem(String str, MediaBrowserCompat$ItemCallback mediaBrowserCompat$ItemCallback) {
        if (this.mServiceBinderWrapper == null) {
            this.mBrowserFwk.getItem(str, mediaBrowserCompat$ItemCallback.mItemCallbackFwk);
        } else {
            super.getItem(str, mediaBrowserCompat$ItemCallback);
        }
    }
}
