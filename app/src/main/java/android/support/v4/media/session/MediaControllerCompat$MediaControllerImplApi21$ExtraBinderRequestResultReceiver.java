package android.support.v4.media.session;

import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.hu;
import defpackage.mp3;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver extends ResultReceiver {
    private WeakReference<MediaControllerCompat$MediaControllerImplApi21> mMediaControllerImpl;

    public MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver(MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21) {
        super(null);
        this.mMediaControllerImpl = new WeakReference<>(mediaControllerCompat$MediaControllerImplApi21);
    }

    @Override // android.os.ResultReceiver
    public void onReceiveResult(int i, Bundle bundle) {
        MediaControllerCompat$MediaControllerImplApi21 mediaControllerCompat$MediaControllerImplApi21 = this.mMediaControllerImpl.get();
        if (mediaControllerCompat$MediaControllerImplApi21 == null || bundle == null) {
            return;
        }
        synchronized (mediaControllerCompat$MediaControllerImplApi21.mLock) {
            mediaControllerCompat$MediaControllerImplApi21.mSessionToken.setExtraBinder(IMediaSession$Stub.asInterface(hu.a(bundle, MediaSessionCompat.KEY_EXTRA_BINDER)));
            mediaControllerCompat$MediaControllerImplApi21.mSessionToken.setSession2Token(mp3.b(bundle, MediaSessionCompat.KEY_SESSION2_TOKEN));
            mediaControllerCompat$MediaControllerImplApi21.processPendingCallbacksLocked();
        }
    }
}
