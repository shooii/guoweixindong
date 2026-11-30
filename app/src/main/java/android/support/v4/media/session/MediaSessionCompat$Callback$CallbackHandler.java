package android.support.v4.media.session;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.yu2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$Callback$CallbackHandler extends Handler {
    private static final int MSG_MEDIA_PLAY_PAUSE_KEY_DOUBLE_TAP_TIMEOUT = 1;
    final /* synthetic */ MediaSessionCompat$Callback this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSessionCompat$Callback$CallbackHandler(MediaSessionCompat$Callback mediaSessionCompat$Callback, Looper looper) {
        super(looper);
        this.this$0 = mediaSessionCompat$Callback;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl;
        MediaSessionCompat$Callback mediaSessionCompat$Callback;
        MediaSessionCompat$Callback$CallbackHandler mediaSessionCompat$Callback$CallbackHandler;
        if (message.what == 1) {
            synchronized (this.this$0.mLock) {
                mediaSessionCompat$MediaSessionImpl = this.this$0.mSessionImpl.get();
                mediaSessionCompat$Callback = this.this$0;
                mediaSessionCompat$Callback$CallbackHandler = mediaSessionCompat$Callback.mCallbackHandler;
            }
            if (mediaSessionCompat$MediaSessionImpl == null || mediaSessionCompat$Callback != mediaSessionCompat$MediaSessionImpl.getCallback() || mediaSessionCompat$Callback$CallbackHandler == null) {
                return;
            }
            mediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo((yu2) message.obj);
            this.this$0.handleMediaPlayPauseIfPendingOnHandler(mediaSessionCompat$MediaSessionImpl, mediaSessionCompat$Callback$CallbackHandler);
            mediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo(null);
        }
    }
}
