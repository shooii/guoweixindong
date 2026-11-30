package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController$Callback;
import android.media.session.MediaController$PlaybackInfo;
import android.media.session.MediaSession$QueueItem;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.support.v4.media.MediaMetadataCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaControllerCompat$Callback$MediaControllerCallbackApi21 extends MediaController$Callback {
    private final WeakReference<MediaControllerCompat$Callback> mCallback;

    public MediaControllerCompat$Callback$MediaControllerCallbackApi21(MediaControllerCompat$Callback mediaControllerCompat$Callback) {
        this.mCallback = new WeakReference<>(mediaControllerCompat$Callback);
    }

    @Override // android.media.session.MediaController$Callback
    public void onAudioInfoChanged(MediaController$PlaybackInfo mediaController$PlaybackInfo) {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onAudioInfoChanged(new MediaControllerCompat$PlaybackInfo(mediaController$PlaybackInfo.getPlaybackType(), AudioAttributesCompat.d(mediaController$PlaybackInfo.getAudioAttributes()), mediaController$PlaybackInfo.getVolumeControl(), mediaController$PlaybackInfo.getMaxVolume(), mediaController$PlaybackInfo.getCurrentVolume()));
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onExtrasChanged(Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onExtrasChanged(bundle);
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onMetadataChanged(MediaMetadata mediaMetadata) {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onMetadataChanged(MediaMetadataCompat.fromMediaMetadata(mediaMetadata));
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onPlaybackStateChanged(PlaybackState playbackState) {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback == null || mediaControllerCompat$Callback.mIControllerCallback != null) {
            return;
        }
        mediaControllerCompat$Callback.onPlaybackStateChanged(PlaybackStateCompat.fromPlaybackState(playbackState));
    }

    @Override // android.media.session.MediaController$Callback
    public void onQueueChanged(List<MediaSession$QueueItem> list) {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onQueueChanged(MediaSessionCompat$QueueItem.fromQueueItemList(list));
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onQueueTitleChanged(CharSequence charSequence) {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onQueueTitleChanged(charSequence);
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onSessionDestroyed() {
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onSessionDestroyed();
        }
    }

    @Override // android.media.session.MediaController$Callback
    public void onSessionEvent(String str, Bundle bundle) {
        MediaSessionCompat.ensureClassLoader(bundle);
        MediaControllerCompat$Callback mediaControllerCompat$Callback = this.mCallback.get();
        if (mediaControllerCompat$Callback != null) {
            mediaControllerCompat$Callback.onSessionEvent(str, bundle);
        }
    }
}
