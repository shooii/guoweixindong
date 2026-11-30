package android.support.v4.media.session;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import defpackage.de5;
import defpackage.yu2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface MediaSessionCompat$MediaSessionImpl {
    MediaSessionCompat$Callback getCallback();

    String getCallingPackage();

    yu2 getCurrentControllerInfo();

    Object getMediaSession();

    PlaybackStateCompat getPlaybackState();

    Object getRemoteControlClient();

    MediaSessionCompat$Token getSessionToken();

    boolean isActive();

    void release();

    void sendSessionEvent(String str, Bundle bundle);

    void setActive(boolean z);

    void setCallback(MediaSessionCompat$Callback mediaSessionCompat$Callback, Handler handler);

    void setCaptioningEnabled(boolean z);

    void setCurrentControllerInfo(yu2 yu2Var);

    void setExtras(Bundle bundle);

    void setFlags(int i);

    void setMediaButtonReceiver(PendingIntent pendingIntent);

    void setMetadata(MediaMetadataCompat mediaMetadataCompat);

    void setPlaybackState(PlaybackStateCompat playbackStateCompat);

    void setPlaybackToLocal(int i);

    void setPlaybackToRemote(de5 de5Var);

    void setQueue(List<MediaSessionCompat$QueueItem> list);

    void setQueueTitle(CharSequence charSequence);

    void setRatingType(int i);

    void setRegistrationCallback(MediaSessionCompat$RegistrationCallback mediaSessionCompat$RegistrationCallback, Handler handler);

    void setRepeatMode(int i);

    void setSessionActivity(PendingIntent pendingIntent);

    void setShuffleMode(int i);
}
