package android.support.v4.media.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface MediaControllerCompat$MediaControllerImpl {
    void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat);

    void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat, int i);

    void adjustVolume(int i, int i2);

    boolean dispatchMediaButtonEvent(KeyEvent keyEvent);

    Bundle getExtras();

    long getFlags();

    Object getMediaController();

    MediaMetadataCompat getMetadata();

    String getPackageName();

    MediaControllerCompat$PlaybackInfo getPlaybackInfo();

    PlaybackStateCompat getPlaybackState();

    List<MediaSessionCompat$QueueItem> getQueue();

    CharSequence getQueueTitle();

    int getRatingType();

    int getRepeatMode();

    PendingIntent getSessionActivity();

    Bundle getSessionInfo();

    int getShuffleMode();

    MediaControllerCompat$TransportControls getTransportControls();

    boolean isCaptioningEnabled();

    boolean isSessionReady();

    void registerCallback(MediaControllerCompat$Callback mediaControllerCompat$Callback, Handler handler);

    void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat);

    void sendCommand(String str, Bundle bundle, ResultReceiver resultReceiver);

    void setVolumeTo(int i, int i2);

    void unregisterCallback(MediaControllerCompat$Callback mediaControllerCompat$Callback);
}
