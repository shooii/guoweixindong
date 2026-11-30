package android.support.v4.media;

import android.content.ComponentName;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$1 implements Runnable {
    final /* synthetic */ MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection this$1;
    final /* synthetic */ IBinder val$binder;
    final /* synthetic */ ComponentName val$name;

    public MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$1(MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection, ComponentName componentName, IBinder iBinder) {
        this.this$1 = mediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection;
        this.val$name = componentName;
        this.val$binder = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z = MediaBrowserCompat.DEBUG;
        if (z) {
            Objects.toString(this.val$name);
            Objects.toString(this.val$binder);
            this.this$1.this$0.dump();
        }
        if (this.this$1.isCurrent("onServiceConnected")) {
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase.mServiceBinderWrapper = new MediaBrowserCompat$ServiceBinderWrapper(this.val$binder, mediaBrowserCompat$MediaBrowserImplBase.mRootHints);
            this.this$1.this$0.mCallbacksMessenger = new Messenger(this.this$1.this$0.mHandler);
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase2 = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase2.mHandler.setCallbacksMessenger(mediaBrowserCompat$MediaBrowserImplBase2.mCallbacksMessenger);
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase3 = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase3.mState = 2;
            if (z) {
                try {
                    mediaBrowserCompat$MediaBrowserImplBase3.dump();
                } catch (RemoteException unused) {
                    Log.w("MediaBrowserCompat", "RemoteException during connect for " + this.this$1.this$0.mServiceComponent);
                    if (MediaBrowserCompat.DEBUG) {
                        this.this$1.this$0.dump();
                        return;
                    }
                    return;
                }
            }
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase4 = this.this$1.this$0;
            mediaBrowserCompat$MediaBrowserImplBase4.mServiceBinderWrapper.connect(mediaBrowserCompat$MediaBrowserImplBase4.mContext, mediaBrowserCompat$MediaBrowserImplBase4.mCallbacksMessenger);
        }
    }
}
