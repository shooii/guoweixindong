package android.support.v4.media.session;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class MediaSessionCompat$RegistrationCallbackHandler extends Handler {
    private static final int MSG_CALLBACK_REGISTERED = 1001;
    private static final int MSG_CALLBACK_UNREGISTERED = 1002;
    private final MediaSessionCompat$RegistrationCallback mCallback;

    public MediaSessionCompat$RegistrationCallbackHandler(Looper looper, MediaSessionCompat$RegistrationCallback mediaSessionCompat$RegistrationCallback) {
        super(looper);
        this.mCallback = mediaSessionCompat$RegistrationCallback;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        super.handleMessage(message);
        int i = message.what;
        if (i == 1001) {
            this.mCallback.onCallbackRegistered(message.arg1, message.arg2);
        } else {
            if (i != 1002) {
                return;
            }
            this.mCallback.onCallbackUnregistered(message.arg1, message.arg2);
        }
    }

    public void postCallbackRegistered(int i, int i2) {
        obtainMessage(1001, i, i2).sendToTarget();
    }

    public void postCallbackUnregistered(int i, int i2) {
        obtainMessage(1002, i, i2).sendToTarget();
    }
}
