package android.support.v4.media.session;

import android.content.Intent;
import android.media.session.MediaSession$Callback;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class MediaSessionCompat$Callback {
    MediaSessionCompat$Callback$CallbackHandler mCallbackHandler;
    private boolean mMediaPlayPausePendingOnHandler;
    final Object mLock = new Object();
    final MediaSession$Callback mCallbackFwk = new MediaSessionCompat$Callback$MediaSessionCallbackApi21(this);
    WeakReference<MediaSessionCompat$MediaSessionImpl> mSessionImpl = new WeakReference<>(null);

    public void handleMediaPlayPauseIfPendingOnHandler(MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl, Handler handler) {
        if (this.mMediaPlayPausePendingOnHandler) {
            this.mMediaPlayPausePendingOnHandler = false;
            handler.removeMessages(1);
            PlaybackStateCompat playbackState = mediaSessionCompat$MediaSessionImpl.getPlaybackState();
            long actions = playbackState == null ? 0L : playbackState.getActions();
            boolean z = playbackState != null && playbackState.getState() == 3;
            boolean z2 = (516 & actions) != 0;
            boolean z3 = (actions & 514) != 0;
            if (z && z3) {
                onPause();
            } else {
                if (z || !z2) {
                    return;
                }
                onPlay();
            }
        }
    }

    public boolean onMediaButtonEvent(Intent intent) {
        return false;
    }

    public void setSessionImpl(MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl, Handler handler) {
        synchronized (this.mLock) {
            try {
                this.mSessionImpl = new WeakReference<>(mediaSessionCompat$MediaSessionImpl);
                MediaSessionCompat$Callback$CallbackHandler mediaSessionCompat$Callback$CallbackHandler = this.mCallbackHandler;
                MediaSessionCompat$Callback$CallbackHandler mediaSessionCompat$Callback$CallbackHandler2 = null;
                if (mediaSessionCompat$Callback$CallbackHandler != null) {
                    mediaSessionCompat$Callback$CallbackHandler.removeCallbacksAndMessages(null);
                }
                if (mediaSessionCompat$MediaSessionImpl != null && handler != null) {
                    mediaSessionCompat$Callback$CallbackHandler2 = new MediaSessionCompat$Callback$CallbackHandler(this, handler.getLooper());
                }
                this.mCallbackHandler = mediaSessionCompat$Callback$CallbackHandler2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
    }

    public void onSetRating(RatingCompat ratingCompat, Bundle bundle) {
    }

    public void onFastForward() {
    }

    public void onPause() {
    }

    public void onPlay() {
    }

    public void onPrepare() {
    }

    public void onRewind() {
    }

    public void onSkipToNext() {
    }

    public void onSkipToPrevious() {
    }

    public void onStop() {
    }

    public void onAddQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    public void onRemoveQueueItem(MediaDescriptionCompat mediaDescriptionCompat) {
    }

    @Deprecated
    public void onRemoveQueueItemAt(int i) {
    }

    public void onSeekTo(long j) {
    }

    public void onSetCaptioningEnabled(boolean z) {
    }

    public void onSetPlaybackSpeed(float f) {
    }

    public void onSetRating(RatingCompat ratingCompat) {
    }

    public void onSetRepeatMode(int i) {
    }

    public void onSetShuffleMode(int i) {
    }

    public void onSkipToQueueItem(long j) {
    }

    public void onCustomAction(String str, Bundle bundle) {
    }

    public void onPlayFromMediaId(String str, Bundle bundle) {
    }

    public void onPlayFromSearch(String str, Bundle bundle) {
    }

    public void onPlayFromUri(Uri uri, Bundle bundle) {
    }

    public void onPrepareFromMediaId(String str, Bundle bundle) {
    }

    public void onPrepareFromSearch(String str, Bundle bundle) {
    }

    public void onPrepareFromUri(Uri uri, Bundle bundle) {
    }

    public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }
}
