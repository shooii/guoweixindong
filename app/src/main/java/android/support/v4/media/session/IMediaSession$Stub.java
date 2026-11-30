package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class IMediaSession$Stub extends Binder implements IMediaSession {
    private static final String DESCRIPTOR = "android.support.v4.media.session.IMediaSession";
    static final int TRANSACTION_addQueueItem = 41;
    static final int TRANSACTION_addQueueItemAt = 42;
    static final int TRANSACTION_adjustVolume = 11;
    static final int TRANSACTION_fastForward = 22;
    static final int TRANSACTION_getExtras = 31;
    static final int TRANSACTION_getFlags = 9;
    static final int TRANSACTION_getLaunchPendingIntent = 8;
    static final int TRANSACTION_getMetadata = 27;
    static final int TRANSACTION_getPackageName = 6;
    static final int TRANSACTION_getPlaybackState = 28;
    static final int TRANSACTION_getQueue = 29;
    static final int TRANSACTION_getQueueTitle = 30;
    static final int TRANSACTION_getRatingType = 32;
    static final int TRANSACTION_getRepeatMode = 37;
    static final int TRANSACTION_getSessionInfo = 50;
    static final int TRANSACTION_getShuffleMode = 47;
    static final int TRANSACTION_getTag = 7;
    static final int TRANSACTION_getVolumeAttributes = 10;
    static final int TRANSACTION_isCaptioningEnabled = 45;
    static final int TRANSACTION_isShuffleModeEnabledRemoved = 38;
    static final int TRANSACTION_isTransportControlEnabled = 5;
    static final int TRANSACTION_next = 20;
    static final int TRANSACTION_pause = 18;
    static final int TRANSACTION_play = 13;
    static final int TRANSACTION_playFromMediaId = 14;
    static final int TRANSACTION_playFromSearch = 15;
    static final int TRANSACTION_playFromUri = 16;
    static final int TRANSACTION_prepare = 33;
    static final int TRANSACTION_prepareFromMediaId = 34;
    static final int TRANSACTION_prepareFromSearch = 35;
    static final int TRANSACTION_prepareFromUri = 36;
    static final int TRANSACTION_previous = 21;
    static final int TRANSACTION_rate = 25;
    static final int TRANSACTION_rateWithExtras = 51;
    static final int TRANSACTION_registerCallbackListener = 3;
    static final int TRANSACTION_removeQueueItem = 43;
    static final int TRANSACTION_removeQueueItemAt = 44;
    static final int TRANSACTION_rewind = 23;
    static final int TRANSACTION_seekTo = 24;
    static final int TRANSACTION_sendCommand = 1;
    static final int TRANSACTION_sendCustomAction = 26;
    static final int TRANSACTION_sendMediaButton = 2;
    static final int TRANSACTION_setCaptioningEnabled = 46;
    static final int TRANSACTION_setPlaybackSpeed = 49;
    static final int TRANSACTION_setRepeatMode = 39;
    static final int TRANSACTION_setShuffleMode = 48;
    static final int TRANSACTION_setShuffleModeEnabledRemoved = 40;
    static final int TRANSACTION_setVolumeTo = 12;
    static final int TRANSACTION_skipToQueueItem = 17;
    static final int TRANSACTION_stop = 19;
    static final int TRANSACTION_unregisterCallbackListener = 4;

    public IMediaSession$Stub() {
        attachInterface(this, DESCRIPTOR);
    }

    public static IMediaSession asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface(DESCRIPTOR);
        return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof IMediaSession)) ? new IMediaSession$Stub$Proxy(iBinder) : (IMediaSession) iInterfaceQueryLocalInterface;
    }

    public static IMediaSession getDefaultImpl() {
        return IMediaSession$Stub$Proxy.sDefaultImpl;
    }

    public static boolean setDefaultImpl(IMediaSession iMediaSession) {
        if (IMediaSession$Stub$Proxy.sDefaultImpl != null) {
            uk5.a("setDefaultImpl() called twice");
            return false;
        }
        if (iMediaSession == null) {
            return false;
        }
        IMediaSession$Stub$Proxy.sDefaultImpl = iMediaSession;
        return true;
    }

    @Override // android.os.Binder
    public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1598968902) {
            parcel2.writeString(DESCRIPTOR);
            return true;
        }
        switch (i) {
            case 1:
                parcel.enforceInterface(DESCRIPTOR);
                sendCommand(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat$ResultReceiverWrapper.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 2:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zSendMediaButton = sendMediaButton(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeInt(zSendMediaButton ? 1 : 0);
                return true;
            case 3:
                parcel.enforceInterface(DESCRIPTOR);
                registerCallbackListener(IMediaControllerCallback$Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 4:
                parcel.enforceInterface(DESCRIPTOR);
                unregisterCallbackListener(IMediaControllerCallback$Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 5:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zIsTransportControlEnabled = isTransportControlEnabled();
                parcel2.writeNoException();
                parcel2.writeInt(zIsTransportControlEnabled ? 1 : 0);
                return true;
            case 6:
                parcel.enforceInterface(DESCRIPTOR);
                String packageName = getPackageName();
                parcel2.writeNoException();
                parcel2.writeString(packageName);
                return true;
            case 7:
                parcel.enforceInterface(DESCRIPTOR);
                String tag = getTag();
                parcel2.writeNoException();
                parcel2.writeString(tag);
                return true;
            case 8:
                parcel.enforceInterface(DESCRIPTOR);
                PendingIntent launchPendingIntent = getLaunchPendingIntent();
                parcel2.writeNoException();
                if (launchPendingIntent != null) {
                    parcel2.writeInt(1);
                    launchPendingIntent.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 9:
                parcel.enforceInterface(DESCRIPTOR);
                long flags = getFlags();
                parcel2.writeNoException();
                parcel2.writeLong(flags);
                return true;
            case 10:
                parcel.enforceInterface(DESCRIPTOR);
                ParcelableVolumeInfo volumeAttributes = getVolumeAttributes();
                parcel2.writeNoException();
                if (volumeAttributes != null) {
                    parcel2.writeInt(1);
                    volumeAttributes.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 11:
                parcel.enforceInterface(DESCRIPTOR);
                adjustVolume(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 12:
                parcel.enforceInterface(DESCRIPTOR);
                setVolumeTo(parcel.readInt(), parcel.readInt(), parcel.readString());
                parcel2.writeNoException();
                return true;
            case 13:
                parcel.enforceInterface(DESCRIPTOR);
                play();
                parcel2.writeNoException();
                return true;
            case 14:
                parcel.enforceInterface(DESCRIPTOR);
                playFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 15:
                parcel.enforceInterface(DESCRIPTOR);
                playFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 16:
                parcel.enforceInterface(DESCRIPTOR);
                playFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 17:
                parcel.enforceInterface(DESCRIPTOR);
                skipToQueueItem(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 18:
                parcel.enforceInterface(DESCRIPTOR);
                pause();
                parcel2.writeNoException();
                return true;
            case 19:
                parcel.enforceInterface(DESCRIPTOR);
                stop();
                parcel2.writeNoException();
                return true;
            case 20:
                parcel.enforceInterface(DESCRIPTOR);
                next();
                parcel2.writeNoException();
                return true;
            case 21:
                parcel.enforceInterface(DESCRIPTOR);
                previous();
                parcel2.writeNoException();
                return true;
            case 22:
                parcel.enforceInterface(DESCRIPTOR);
                fastForward();
                parcel2.writeNoException();
                return true;
            case 23:
                parcel.enforceInterface(DESCRIPTOR);
                rewind();
                parcel2.writeNoException();
                return true;
            case 24:
                parcel.enforceInterface(DESCRIPTOR);
                seekTo(parcel.readLong());
                parcel2.writeNoException();
                return true;
            case 25:
                parcel.enforceInterface(DESCRIPTOR);
                rate(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case 26:
                parcel.enforceInterface(DESCRIPTOR);
                sendCustomAction(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_getMetadata /* 27 */:
                parcel.enforceInterface(DESCRIPTOR);
                MediaMetadataCompat metadata = getMetadata();
                parcel2.writeNoException();
                if (metadata != null) {
                    parcel2.writeInt(1);
                    metadata.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case TRANSACTION_getPlaybackState /* 28 */:
                parcel.enforceInterface(DESCRIPTOR);
                PlaybackStateCompat playbackState = getPlaybackState();
                parcel2.writeNoException();
                if (playbackState != null) {
                    parcel2.writeInt(1);
                    playbackState.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case TRANSACTION_getQueue /* 29 */:
                parcel.enforceInterface(DESCRIPTOR);
                List<MediaSessionCompat$QueueItem> queue = getQueue();
                parcel2.writeNoException();
                parcel2.writeTypedList(queue);
                return true;
            case TRANSACTION_getQueueTitle /* 30 */:
                parcel.enforceInterface(DESCRIPTOR);
                CharSequence queueTitle = getQueueTitle();
                parcel2.writeNoException();
                if (queueTitle != null) {
                    parcel2.writeInt(1);
                    TextUtils.writeToParcel(queueTitle, parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case TRANSACTION_getExtras /* 31 */:
                parcel.enforceInterface(DESCRIPTOR);
                Bundle extras = getExtras();
                parcel2.writeNoException();
                if (extras != null) {
                    parcel2.writeInt(1);
                    extras.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case 32:
                parcel.enforceInterface(DESCRIPTOR);
                int ratingType = getRatingType();
                parcel2.writeNoException();
                parcel2.writeInt(ratingType);
                return true;
            case 33:
                parcel.enforceInterface(DESCRIPTOR);
                prepare();
                parcel2.writeNoException();
                return true;
            case TRANSACTION_prepareFromMediaId /* 34 */:
                parcel.enforceInterface(DESCRIPTOR);
                prepareFromMediaId(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_prepareFromSearch /* 35 */:
                parcel.enforceInterface(DESCRIPTOR);
                prepareFromSearch(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_prepareFromUri /* 36 */:
                parcel.enforceInterface(DESCRIPTOR);
                prepareFromUri(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_getRepeatMode /* 37 */:
                parcel.enforceInterface(DESCRIPTOR);
                int repeatMode = getRepeatMode();
                parcel2.writeNoException();
                parcel2.writeInt(repeatMode);
                return true;
            case TRANSACTION_isShuffleModeEnabledRemoved /* 38 */:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zIsShuffleModeEnabledRemoved = isShuffleModeEnabledRemoved();
                parcel2.writeNoException();
                parcel2.writeInt(zIsShuffleModeEnabledRemoved ? 1 : 0);
                return true;
            case TRANSACTION_setRepeatMode /* 39 */:
                parcel.enforceInterface(DESCRIPTOR);
                setRepeatMode(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case TRANSACTION_setShuffleModeEnabledRemoved /* 40 */:
                parcel.enforceInterface(DESCRIPTOR);
                setShuffleModeEnabledRemoved(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_addQueueItem /* 41 */:
                parcel.enforceInterface(DESCRIPTOR);
                addQueueItem(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_addQueueItemAt /* 42 */:
                parcel.enforceInterface(DESCRIPTOR);
                addQueueItemAt(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                parcel2.writeNoException();
                return true;
            case TRANSACTION_removeQueueItem /* 43 */:
                parcel.enforceInterface(DESCRIPTOR);
                removeQueueItem(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_removeQueueItemAt /* 44 */:
                parcel.enforceInterface(DESCRIPTOR);
                removeQueueItemAt(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case TRANSACTION_isCaptioningEnabled /* 45 */:
                parcel.enforceInterface(DESCRIPTOR);
                boolean zIsCaptioningEnabled = isCaptioningEnabled();
                parcel2.writeNoException();
                parcel2.writeInt(zIsCaptioningEnabled ? 1 : 0);
                return true;
            case TRANSACTION_setCaptioningEnabled /* 46 */:
                parcel.enforceInterface(DESCRIPTOR);
                setCaptioningEnabled(parcel.readInt() != 0);
                parcel2.writeNoException();
                return true;
            case TRANSACTION_getShuffleMode /* 47 */:
                parcel.enforceInterface(DESCRIPTOR);
                int shuffleMode = getShuffleMode();
                parcel2.writeNoException();
                parcel2.writeInt(shuffleMode);
                return true;
            case TRANSACTION_setShuffleMode /* 48 */:
                parcel.enforceInterface(DESCRIPTOR);
                setShuffleMode(parcel.readInt());
                parcel2.writeNoException();
                return true;
            case TRANSACTION_setPlaybackSpeed /* 49 */:
                parcel.enforceInterface(DESCRIPTOR);
                setPlaybackSpeed(parcel.readFloat());
                parcel2.writeNoException();
                return true;
            case TRANSACTION_getSessionInfo /* 50 */:
                parcel.enforceInterface(DESCRIPTOR);
                Bundle sessionInfo = getSessionInfo();
                parcel2.writeNoException();
                if (sessionInfo != null) {
                    parcel2.writeInt(1);
                    sessionInfo.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            case TRANSACTION_rateWithExtras /* 51 */:
                parcel.enforceInterface(DESCRIPTOR);
                rateWithExtras(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this;
    }
}
