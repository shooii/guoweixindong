package android.support.v4.media;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection implements ServiceConnection {
    final /* synthetic */ MediaBrowserCompat$MediaBrowserImplBase this$0;

    public MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection(MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase) {
        this.this$0 = mediaBrowserCompat$MediaBrowserImplBase;
    }

    private void postOrRun(Runnable runnable) {
        if (Thread.currentThread() == this.this$0.mHandler.getLooper().getThread()) {
            runnable.run();
        } else {
            this.this$0.mHandler.post(runnable);
        }
    }

    public boolean isCurrent(String str) {
        int i;
        MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase = this.this$0;
        if (mediaBrowserCompat$MediaBrowserImplBase.mServiceConnection == this && (i = mediaBrowserCompat$MediaBrowserImplBase.mState) != 0 && i != 1) {
            return true;
        }
        int i2 = mediaBrowserCompat$MediaBrowserImplBase.mState;
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        Objects.toString(mediaBrowserCompat$MediaBrowserImplBase.mServiceComponent);
        Objects.toString(this.this$0.mServiceConnection);
        toString();
        return false;
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        postOrRun(new MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$1(this, componentName, iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        postOrRun(new MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection$2(this, componentName));
    }
}
