package android.support.v4.media;

import android.media.browse.MediaBrowser$ConnectionCallback;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$ConnectionCallback$ConnectionCallbackApi21 extends MediaBrowser$ConnectionCallback {
    final /* synthetic */ MediaBrowserCompat$ConnectionCallback this$0;

    public MediaBrowserCompat$ConnectionCallback$ConnectionCallbackApi21(MediaBrowserCompat$ConnectionCallback mediaBrowserCompat$ConnectionCallback) {
        this.this$0 = mediaBrowserCompat$ConnectionCallback;
    }

    @Override // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnected() {
        MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal = this.this$0.mConnectionCallbackInternal;
        if (mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal != null) {
            mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal.onConnected();
        }
        this.this$0.onConnected();
    }

    @Override // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnectionFailed() {
        MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal = this.this$0.mConnectionCallbackInternal;
        if (mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal != null) {
            mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal.onConnectionFailed();
        }
        this.this$0.onConnectionFailed();
    }

    @Override // android.media.browse.MediaBrowser$ConnectionCallback
    public void onConnectionSuspended() {
        MediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal = this.this$0.mConnectionCallbackInternal;
        if (mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal != null) {
            mediaBrowserCompat$ConnectionCallback$ConnectionCallbackInternal.onConnectionSuspended();
        }
        this.this$0.onConnectionSuspended();
    }
}
