package android.support.v4.media;

import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase$2 implements Runnable {
    final /* synthetic */ MediaBrowserCompat$MediaBrowserImplBase this$0;

    public MediaBrowserCompat$MediaBrowserImplBase$2(MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase) {
        this.this$0 = mediaBrowserCompat$MediaBrowserImplBase;
    }

    @Override // java.lang.Runnable
    public void run() {
        MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase = this.this$0;
        Messenger messenger = mediaBrowserCompat$MediaBrowserImplBase.mCallbacksMessenger;
        if (messenger != null) {
            try {
                mediaBrowserCompat$MediaBrowserImplBase.mServiceBinderWrapper.disconnect(messenger);
            } catch (RemoteException unused) {
                Log.w("MediaBrowserCompat", "RemoteException during connect for " + this.this$0.mServiceComponent);
            }
        }
        MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase2 = this.this$0;
        int i = mediaBrowserCompat$MediaBrowserImplBase2.mState;
        mediaBrowserCompat$MediaBrowserImplBase2.forceCloseConnection();
        if (i != 0) {
            this.this$0.mState = i;
        }
        if (MediaBrowserCompat.DEBUG) {
            this.this$0.dump();
        }
    }
}
