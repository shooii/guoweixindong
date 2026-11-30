package android.support.v4.media;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$2 implements Runnable {
    final /* synthetic */ MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection this$1;
    final /* synthetic */ ComponentName val$name;

    public MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$2(MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection, ComponentName componentName) {
        this.this$1 = mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection;
        this.val$name = componentName;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (MediaBrowserCompat.DEBUG) {
            Objects.toString(this.val$name);
            toString();
            Objects.toString(this.this$1.this$0.mServiceConnection);
            this.this$1.this$0.dump();
        }
        if (this.this$1.isCurrent("onServiceDisconnected")) {
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase.mServiceBinderWrapper = null;
            mediaBrowserCompat$MediaBrowserImplBase.mCallbacksMessenger = null;
            mediaBrowserCompat$MediaBrowserImplBase.mHandler.setCallbacksMessenger(null);
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase2 = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase2.mState = 4;
            mediaBrowserCompat$MediaBrowserImplBase2.mCallback.onConnectionSuspended();
        }
    }
}
