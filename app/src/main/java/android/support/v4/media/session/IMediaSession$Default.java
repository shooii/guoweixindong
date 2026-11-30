package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class IMediaSession$Default implements IMediaSession {
    @Override // android.os.IInterface
    public IBinder asBinder() {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public Bundle getExtras() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public long getFlags() throws RemoteException {
        return 0L;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public PendingIntent getLaunchPendingIntent() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public MediaMetadataCompat getMetadata() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public String getPackageName() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public PlaybackStateCompat getPlaybackState() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public List<MediaSessionCompat$QueueItem> getQueue() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public CharSequence getQueueTitle() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getRatingType() throws RemoteException {
        return 0;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getRepeatMode() throws RemoteException {
        return 0;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public Bundle getSessionInfo() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getShuffleMode() throws RemoteException {
        return 0;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public String getTag() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public ParcelableVolumeInfo getVolumeAttributes() throws RemoteException {
        return null;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isCaptioningEnabled() throws RemoteException {
        return false;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isShuffleModeEnabledRemoved() throws RemoteException {
        return false;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isTransportControlEnabled() throws RemoteException {
        return false;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean sendMediaButton(KeyEvent keyEvent) throws RemoteException {
        return false;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void fastForward() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void next() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void pause() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void play() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepare() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void previous() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rewind() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void stop() throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rate(RatingCompat ratingCompat) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void removeQueueItemAt(int i) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void seekTo(long j) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setCaptioningEnabled(boolean z) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setPlaybackSpeed(float f) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setRepeatMode(int i) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setShuffleMode(int i) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setShuffleModeEnabledRemoved(boolean z) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void skipToQueueItem(long j) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat, int i) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromMediaId(String str, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromSearch(String str, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromUri(Uri uri, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromMediaId(String str, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromSearch(String str, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromUri(Uri uri, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rateWithExtras(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void sendCustomAction(String str, Bundle bundle) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void adjustVolume(int i, int i2, String str) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void sendCommand(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) throws RemoteException {
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setVolumeTo(int i, int i2, String str) throws RemoteException {
    }
}
