package android.support.v4.media.session;

import android.media.session.MediaController$Callback;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder$DeathRecipient;
import android.os.Message;
import android.support.v4.media.MediaMetadataCompat;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class MediaControllerCompat$Callback implements IBinder$DeathRecipient {
    final MediaController$Callback mCallbackFwk = new MediaControllerCompat$Callback$MediaControllerCallbackApi21(this);
    MediaControllerCompat$Callback$MessageHandler mHandler;
    IMediaControllerCallback mIControllerCallback;

    @Override // android.os.IBinder$DeathRecipient
    public void binderDied() {
        postToHandler(8, null, null);
    }

    public IMediaControllerCallback getIControllerCallback() {
        return this.mIControllerCallback;
    }

    public void postToHandler(int i, Object obj, Bundle bundle) {
        MediaControllerCompat$Callback$MessageHandler mediaControllerCompat$Callback$MessageHandler = this.mHandler;
        if (mediaControllerCompat$Callback$MessageHandler != null) {
            Message messageObtainMessage = mediaControllerCompat$Callback$MessageHandler.obtainMessage(i, obj);
            messageObtainMessage.setData(bundle);
            messageObtainMessage.sendToTarget();
        }
    }

    public void setHandler(Handler handler) {
        if (handler != null) {
            MediaControllerCompat$Callback$MessageHandler mediaControllerCompat$Callback$MessageHandler = new MediaControllerCompat$Callback$MessageHandler(this, handler.getLooper());
            this.mHandler = mediaControllerCompat$Callback$MessageHandler;
            mediaControllerCompat$Callback$MessageHandler.mRegistered = true;
        } else {
            MediaControllerCompat$Callback$MessageHandler mediaControllerCompat$Callback$MessageHandler2 = this.mHandler;
            if (mediaControllerCompat$Callback$MessageHandler2 != null) {
                mediaControllerCompat$Callback$MessageHandler2.mRegistered = false;
                mediaControllerCompat$Callback$MessageHandler2.removeCallbacksAndMessages(null);
                this.mHandler = null;
            }
        }
    }

    public void onSessionDestroyed() {
    }

    public void onSessionReady() {
    }

    public void onAudioInfoChanged(MediaControllerCompat$PlaybackInfo mediaControllerCompat$PlaybackInfo) {
    }

    public void onCaptioningEnabledChanged(boolean z) {
    }

    public void onExtrasChanged(Bundle bundle) {
    }

    public void onMetadataChanged(MediaMetadataCompat mediaMetadataCompat) {
    }

    public void onPlaybackStateChanged(PlaybackStateCompat playbackStateCompat) {
    }

    public void onQueueChanged(List<MediaSessionCompat$QueueItem> list) {
    }

    public void onQueueTitleChanged(CharSequence charSequence) {
    }

    public void onRepeatModeChanged(int i) {
    }

    public void onShuffleModeChanged(int i) {
    }

    public void onSessionEvent(String str, Bundle bundle) {
    }
}
