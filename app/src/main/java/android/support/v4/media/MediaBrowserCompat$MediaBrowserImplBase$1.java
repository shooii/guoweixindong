package android.support.v4.media;

import android.content.Intent;
import android.util.Log;
import defpackage.q84;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaBrowserCompat$MediaBrowserImplBase$1 implements Runnable {
    final /* synthetic */ MediaBrowserCompat$MediaBrowserImplBase this$0;

    public MediaBrowserCompat$MediaBrowserImplBase$1(MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase) {
        this.this$0 = mediaBrowserCompat$MediaBrowserImplBase;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zBindService;
        MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase = this.this$0;
        if (mediaBrowserCompat$MediaBrowserImplBase.mState == 0) {
            return;
        }
        mediaBrowserCompat$MediaBrowserImplBase.mState = 2;
        if (MediaBrowserCompat.DEBUG && mediaBrowserCompat$MediaBrowserImplBase.mServiceConnection != null) {
            q84.a("mServiceConnection should be null. Instead it is ", this.this$0.mServiceConnection);
            return;
        }
        if (mediaBrowserCompat$MediaBrowserImplBase.mServiceBinderWrapper != null) {
            q84.a("mServiceBinderWrapper should be null. Instead it is ", this.this$0.mServiceBinderWrapper);
            return;
        }
        if (mediaBrowserCompat$MediaBrowserImplBase.mCallbacksMessenger != null) {
            q84.a("mCallbacksMessenger should be null. Instead it is ", this.this$0.mCallbacksMessenger);
            return;
        }
        Intent intent = new Intent("android.media.browse.MediaBrowserService");
        intent.setComponent(this.this$0.mServiceComponent);
        MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase2 = this.this$0;
        mediaBrowserCompat$MediaBrowserImplBase2.mServiceConnection = new MediaBrowserCompat$MediaBrowserImplBase$MediaServiceConnection(mediaBrowserCompat$MediaBrowserImplBase2);
        try {
            MediaBrowserCompat$MediaBrowserImplBase mediaBrowserCompat$MediaBrowserImplBase3 = this.this$0;
            zBindService = mediaBrowserCompat$MediaBrowserImplBase3.mContext.bindService(intent, mediaBrowserCompat$MediaBrowserImplBase3.mServiceConnection, 1);
        } catch (Exception unused) {
            Log.e("MediaBrowserCompat", "Failed binding to service " + this.this$0.mServiceComponent);
            zBindService = false;
        }
        if (!zBindService) {
            this.this$0.forceCloseConnection();
            this.this$0.mCallback.onConnectionFailed();
        }
        if (MediaBrowserCompat.DEBUG) {
            this.this$0.dump();
        }
    }
}
