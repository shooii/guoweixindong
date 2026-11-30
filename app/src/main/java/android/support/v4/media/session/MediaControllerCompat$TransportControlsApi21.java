package android.support.v4.media.session;

import android.media.Rating;
import android.media.session.MediaController$TransportControls;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.RatingCompat;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaControllerCompat$TransportControlsApi21 extends MediaControllerCompat$TransportControls {
    protected final MediaController$TransportControls mControlsFwk;

    public MediaControllerCompat$TransportControlsApi21(MediaController$TransportControls mediaController$TransportControls) {
        this.mControlsFwk = mediaController$TransportControls;
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void fastForward() {
        this.mControlsFwk.fastForward();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void pause() {
        this.mControlsFwk.pause();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void play() {
        this.mControlsFwk.play();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void playFromMediaId(String str, Bundle bundle) {
        this.mControlsFwk.playFromMediaId(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void playFromSearch(String str, Bundle bundle) {
        this.mControlsFwk.playFromSearch(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void playFromUri(Uri uri, Bundle bundle) {
        if (uri == null || Uri.EMPTY.equals(uri)) {
            xm5.a("You must specify a non-empty Uri for playFromUri.");
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI, uri);
        bundle2.putBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS, bundle);
        sendCustomAction(MediaSessionCompat.ACTION_PLAY_FROM_URI, bundle2);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepare() {
        sendCustomAction(MediaSessionCompat.ACTION_PREPARE, (Bundle) null);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromMediaId(String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(MediaSessionCompat.ACTION_ARGUMENT_MEDIA_ID, str);
        bundle2.putBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS, bundle);
        sendCustomAction(MediaSessionCompat.ACTION_PREPARE_FROM_MEDIA_ID, bundle2);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromSearch(String str, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putString(MediaSessionCompat.ACTION_ARGUMENT_QUERY, str);
        bundle2.putBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS, bundle);
        sendCustomAction(MediaSessionCompat.ACTION_PREPARE_FROM_SEARCH, bundle2);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void prepareFromUri(Uri uri, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(MediaSessionCompat.ACTION_ARGUMENT_URI, uri);
        bundle2.putBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS, bundle);
        sendCustomAction(MediaSessionCompat.ACTION_PREPARE_FROM_URI, bundle2);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void rewind() {
        this.mControlsFwk.rewind();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void seekTo(long j) {
        this.mControlsFwk.seekTo(j);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void sendCustomAction(PlaybackStateCompat$CustomAction playbackStateCompat$CustomAction, Bundle bundle) {
        MediaControllerCompat.validateCustomAction(playbackStateCompat$CustomAction.getAction(), bundle);
        this.mControlsFwk.sendCustomAction(playbackStateCompat$CustomAction.getAction(), bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setCaptioningEnabled(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(MediaSessionCompat.ACTION_ARGUMENT_CAPTIONING_ENABLED, z);
        sendCustomAction(MediaSessionCompat.ACTION_SET_CAPTIONING_ENABLED, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setPlaybackSpeed(float f) {
        if (f == BitmapDescriptorFactory.HUE_RED) {
            xm5.a("speed must not be zero");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putFloat(MediaSessionCompat.ACTION_ARGUMENT_PLAYBACK_SPEED, f);
        sendCustomAction(MediaSessionCompat.ACTION_SET_PLAYBACK_SPEED, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setRating(RatingCompat ratingCompat, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(MediaSessionCompat.ACTION_ARGUMENT_RATING, ratingCompat);
        bundle2.putBundle(MediaSessionCompat.ACTION_ARGUMENT_EXTRAS, bundle);
        sendCustomAction(MediaSessionCompat.ACTION_SET_RATING, bundle2);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setRepeatMode(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionCompat.ACTION_ARGUMENT_REPEAT_MODE, i);
        sendCustomAction(MediaSessionCompat.ACTION_SET_REPEAT_MODE, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setShuffleMode(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(MediaSessionCompat.ACTION_ARGUMENT_SHUFFLE_MODE, i);
        sendCustomAction(MediaSessionCompat.ACTION_SET_SHUFFLE_MODE, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void skipToNext() {
        this.mControlsFwk.skipToNext();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void skipToPrevious() {
        this.mControlsFwk.skipToPrevious();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void skipToQueueItem(long j) {
        this.mControlsFwk.skipToQueueItem(j);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void stop() {
        this.mControlsFwk.stop();
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void sendCustomAction(String str, Bundle bundle) {
        MediaControllerCompat.validateCustomAction(str, bundle);
        this.mControlsFwk.sendCustomAction(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaControllerCompat$TransportControls
    public void setRating(RatingCompat ratingCompat) {
        this.mControlsFwk.setRating(ratingCompat != null ? (Rating) ratingCompat.getRating() : null);
    }
}
