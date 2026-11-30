package android.support.v4.media.session;

import android.content.Intent;
import android.media.Rating;
import android.media.session.MediaSession$Callback;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.IBinder;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.RatingCompat;
import android.util.Log;
import defpackage.hu;
import defpackage.mp3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$Callback$MediaSessionCallbackApi21 extends MediaSession$Callback {
    final /* synthetic */ MediaSessionCompat$Callback this$0;

    public MediaSessionCompat$Callback$MediaSessionCallbackApi21(MediaSessionCompat$Callback mediaSessionCompat$Callback) {
        this.this$0 = mediaSessionCompat$Callback;
    }

    private void clearCurrentControllerInfo(MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl) {
        mediaSessionCompat$MediaSessionImpl.setCurrentControllerInfo(null);
    }

    private MediaSessionCompat$MediaSessionImplApi21 getSessionImplIfCallbackIsSet() {
        MediaSessionCompat$MediaSessionImplApi21 mediaSessionCompat$MediaSessionImplApi21;
        synchronized (this.this$0.mLock) {
            mediaSessionCompat$MediaSessionImplApi21 = (MediaSessionCompat$MediaSessionImplApi21) this.this$0.mSessionImpl.get();
        }
        if (mediaSessionCompat$MediaSessionImplApi21 == null || this.this$0 != mediaSessionCompat$MediaSessionImplApi21.getCallback()) {
            return null;
        }
        return mediaSessionCompat$MediaSessionImplApi21;
    }

    @Override // android.media.session.MediaSession$Callback
    public void onCommand(String str, Bundle bundle, ResultReceiver resultReceiver) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        try {
            MediaSessionCompat$QueueItem mediaSessionCompat$QueueItem = null;
            IBinder iBinderAsBinder = null;
            mediaSessionCompat$QueueItem = null;
            if (str.equals(MediaControllerCompat.COMMAND_GET_EXTRA_BINDER)) {
                Bundle bundle2 = new Bundle();
                MediaSessionCompat$Token sessionToken = sessionImplIfCallbackIsSet.getSessionToken();
                IMediaSession extraBinder = sessionToken.getExtraBinder();
                if (extraBinder != null) {
                    iBinderAsBinder = extraBinder.asBinder();
                }
                hu.b(bundle2, MediaSessionCompat.KEY_EXTRA_BINDER, iBinderAsBinder);
                mp3.c(bundle2, MediaSessionCompat.KEY_SESSION2_TOKEN, sessionToken.getSession2Token());
                resultReceiver.send(0, bundle2);
            } else if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM)) {
                this.this$0.onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION));
            } else if (str.equals(MediaControllerCompat.COMMAND_ADD_QUEUE_ITEM_AT)) {
                this.this$0.onAddQueueItem((MediaDescriptionCompat) bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION), bundle.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX));
            } else if (str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM)) {
                this.this$0.onRemoveQueueItem((MediaDescriptionCompat) bundle.getParcelable(MediaControllerCompat.COMMAND_ARGUMENT_MEDIA_DESCRIPTION));
            } else if (!str.equals(MediaControllerCompat.COMMAND_REMOVE_QUEUE_ITEM_AT)) {
                this.this$0.onCommand(str, bundle, resultReceiver);
            } else if (sessionImplIfCallbackIsSet.mQueue != null) {
                int i = bundle.getInt(MediaControllerCompat.COMMAND_ARGUMENT_INDEX, -1);
                if (i >= 0 && i < sessionImplIfCallbackIsSet.mQueue.size()) {
                    mediaSessionCompat$QueueItem = sessionImplIfCallbackIsSet.mQueue.get(i);
                }
                if (mediaSessionCompat$QueueItem != null) {
                    this.this$0.onRemoveQueueItem(mediaSessionCompat$QueueItem.getDescription());
                }
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the extra data.");
        }
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onCustomAction(String str, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        try {
            if (str.equals(MediaSessionCompat.ACTION_PLAY_FROM_URI)) {
                Uri uri = (Uri) bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);
                Bundle bundle2 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                MediaSessionCompat.ensureClassLoader(bundle2);
                this.this$0.onPlayFromUri(uri, bundle2);
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE)) {
                this.this$0.onPrepare();
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_MEDIA_ID)) {
                String string = bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_MEDIA_ID);
                Bundle bundle3 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                MediaSessionCompat.ensureClassLoader(bundle3);
                this.this$0.onPrepareFromMediaId(string, bundle3);
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_SEARCH)) {
                String string2 = bundle.getString(MediaSessionCompat.ACTION_ARGUMENT_QUERY);
                Bundle bundle4 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                MediaSessionCompat.ensureClassLoader(bundle4);
                this.this$0.onPrepareFromSearch(string2, bundle4);
            } else if (str.equals(MediaSessionCompat.ACTION_PREPARE_FROM_URI)) {
                Uri uri2 = (Uri) bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI);
                Bundle bundle5 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                MediaSessionCompat.ensureClassLoader(bundle5);
                this.this$0.onPrepareFromUri(uri2, bundle5);
            } else if (str.equals(MediaSessionCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.this$0.onSetCaptioningEnabled(bundle.getBoolean(MediaSessionCompat.ACTION_ARGUMENT_CAPTIONING_ENABLED));
            } else if (str.equals(MediaSessionCompat.ACTION_SET_REPEAT_MODE)) {
                this.this$0.onSetRepeatMode(bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE));
            } else if (str.equals(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE)) {
                this.this$0.onSetShuffleMode(bundle.getInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE));
            } else if (str.equals(MediaSessionCompat.ACTION_SET_RATING)) {
                RatingCompat ratingCompat = (RatingCompat) bundle.getParcelable(MediaSessionCompat.ACTION_ARGUMENT_RATING);
                Bundle bundle6 = bundle.getBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS);
                MediaSessionCompat.ensureClassLoader(bundle6);
                this.this$0.onSetRating(ratingCompat, bundle6);
            } else if (str.equals(MediaSessionCompat.ACTION_SET_PLAYBACK_SPEED)) {
                this.this$0.onSetPlaybackSpeed(bundle.getFloat(MediaSessionCompat.ACTION_ARGUMENT_PLAYBACK_SPEED, 1.0f));
            } else {
                this.this$0.onCustomAction(str, bundle);
            }
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
        }
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onFastForward() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onFastForward();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public boolean onMediaButtonEvent(Intent intent) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return false;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        boolean zOnMediaButtonEvent = this.this$0.onMediaButtonEvent(intent);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
        return zOnMediaButtonEvent || super.onMediaButtonEvent(intent);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPause() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPause();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPlay() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPlay();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPlayFromMediaId(String str, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPlayFromMediaId(str, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPlayFromSearch(String str, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPlayFromSearch(str, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPlayFromUri(Uri uri, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPlayFromUri(uri, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPrepare() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPrepare();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPrepareFromMediaId(String str, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPrepareFromMediaId(str, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPrepareFromSearch(String str, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPrepareFromSearch(str, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onPrepareFromUri(Uri uri, Bundle bundle) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        MediaSessionCompat.ensureClassLoader(bundle);
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onPrepareFromUri(uri, bundle);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onRewind() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onRewind();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSeekTo(long j) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSeekTo(j);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSetPlaybackSpeed(float f) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSetPlaybackSpeed(f);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSetRating(Rating rating) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSetRating(RatingCompat.fromRating(rating));
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSkipToNext() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSkipToNext();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSkipToPrevious() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSkipToPrevious();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onSkipToQueueItem(long j) {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onSkipToQueueItem(j);
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    @Override // android.media.session.MediaSession$Callback
    public void onStop() {
        MediaSessionCompat$MediaSessionImplApi21 sessionImplIfCallbackIsSet = getSessionImplIfCallbackIsSet();
        if (sessionImplIfCallbackIsSet == null) {
            return;
        }
        setCurrentControllerInfo(sessionImplIfCallbackIsSet);
        this.this$0.onStop();
        clearCurrentControllerInfo(sessionImplIfCallbackIsSet);
    }

    private void setCurrentControllerInfo(MediaSessionCompat$MediaSessionImpl mediaSessionCompat$MediaSessionImpl) {
    }

    public void onSetRating(Rating rating, Bundle bundle) {
    }
}
