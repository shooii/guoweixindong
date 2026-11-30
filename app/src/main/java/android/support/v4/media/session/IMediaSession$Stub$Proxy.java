package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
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
public class IMediaSession$Stub$Proxy implements IMediaSession {
    public static IMediaSession sDefaultImpl;
    private IBinder mRemote;

    public IMediaSession$Stub$Proxy(IBinder iBinder) {
        this.mRemote = iBinder;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void addQueueItem(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (mediaDescriptionCompat != null) {
                parcelObtain.writeInt(1);
                mediaDescriptionCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(41, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().addQueueItem(mediaDescriptionCompat);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void addQueueItemAt(MediaDescriptionCompat mediaDescriptionCompat, int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (mediaDescriptionCompat != null) {
                parcelObtain.writeInt(1);
                mediaDescriptionCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(42, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().addQueueItemAt(mediaDescriptionCompat, i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void adjustVolume(int i, int i2, String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str);
            if (this.mRemote.transact(11, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().adjustVolume(i, i2, str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.os.IInterface
    public IBinder asBinder() {
        return this.mRemote;
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void fastForward() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(22, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().fastForward();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public Bundle getExtras() throws RemoteException {
        Bundle extras;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(31, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                extras = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                extras = IMediaSession$Stub.getDefaultImpl().getExtras();
            }
            return extras;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public long getFlags() throws RemoteException {
        long flags;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(9, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                flags = parcelObtain2.readLong();
            } else {
                flags = IMediaSession$Stub.getDefaultImpl().getFlags();
            }
            return flags;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    public String getInterfaceDescriptor() {
        return "android.support.v4.media.session.IMediaSession";
    }

    @Override // android.support.v4.media.session.IMediaSession
    public PendingIntent getLaunchPendingIntent() throws RemoteException {
        PendingIntent launchPendingIntent;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(8, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                launchPendingIntent = parcelObtain2.readInt() != 0 ? (PendingIntent) PendingIntent.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                launchPendingIntent = IMediaSession$Stub.getDefaultImpl().getLaunchPendingIntent();
            }
            return launchPendingIntent;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public MediaMetadataCompat getMetadata() throws RemoteException {
        MediaMetadataCompat mediaMetadataCompatCreateFromParcel;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(27, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                mediaMetadataCompatCreateFromParcel = parcelObtain2.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                mediaMetadataCompatCreateFromParcel = IMediaSession$Stub.getDefaultImpl().getMetadata();
            }
            return mediaMetadataCompatCreateFromParcel;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public String getPackageName() throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(6, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = IMediaSession$Stub.getDefaultImpl().getPackageName();
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public PlaybackStateCompat getPlaybackState() throws RemoteException {
        PlaybackStateCompat playbackStateCompatCreateFromParcel;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(28, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                playbackStateCompatCreateFromParcel = parcelObtain2.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                playbackStateCompatCreateFromParcel = IMediaSession$Stub.getDefaultImpl().getPlaybackState();
            }
            return playbackStateCompatCreateFromParcel;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public List<MediaSessionCompat$QueueItem> getQueue() throws RemoteException {
        List<MediaSessionCompat$QueueItem> listCreateTypedArrayList;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(29, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                listCreateTypedArrayList = parcelObtain2.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR);
            } else {
                listCreateTypedArrayList = IMediaSession$Stub.getDefaultImpl().getQueue();
            }
            return listCreateTypedArrayList;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public CharSequence getQueueTitle() throws RemoteException {
        CharSequence queueTitle;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(30, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                queueTitle = parcelObtain2.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                queueTitle = IMediaSession$Stub.getDefaultImpl().getQueueTitle();
            }
            return queueTitle;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getRatingType() throws RemoteException {
        int ratingType;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(32, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                ratingType = parcelObtain2.readInt();
            } else {
                ratingType = IMediaSession$Stub.getDefaultImpl().getRatingType();
            }
            return ratingType;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getRepeatMode() throws RemoteException {
        int repeatMode;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(37, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                repeatMode = parcelObtain2.readInt();
            } else {
                repeatMode = IMediaSession$Stub.getDefaultImpl().getRepeatMode();
            }
            return repeatMode;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public Bundle getSessionInfo() throws RemoteException {
        Bundle sessionInfo;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(50, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                sessionInfo = parcelObtain2.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                sessionInfo = IMediaSession$Stub.getDefaultImpl().getSessionInfo();
            }
            return sessionInfo;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public int getShuffleMode() throws RemoteException {
        int shuffleMode;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(47, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                shuffleMode = parcelObtain2.readInt();
            } else {
                shuffleMode = IMediaSession$Stub.getDefaultImpl().getShuffleMode();
            }
            return shuffleMode;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public String getTag() throws RemoteException {
        String string;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(7, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } else {
                string = IMediaSession$Stub.getDefaultImpl().getTag();
            }
            return string;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public ParcelableVolumeInfo getVolumeAttributes() throws RemoteException {
        ParcelableVolumeInfo parcelableVolumeInfoCreateFromParcel;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(10, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
                parcelableVolumeInfoCreateFromParcel = parcelObtain2.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcelObtain2) : null;
            } else {
                parcelableVolumeInfoCreateFromParcel = IMediaSession$Stub.getDefaultImpl().getVolumeAttributes();
            }
            return parcelableVolumeInfoCreateFromParcel;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isCaptioningEnabled() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(45, parcelObtain, parcelObtain2, 0) && IMediaSession$Stub.getDefaultImpl() != null) {
                return IMediaSession$Stub.getDefaultImpl().isCaptioningEnabled();
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isShuffleModeEnabledRemoved() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(38, parcelObtain, parcelObtain2, 0) && IMediaSession$Stub.getDefaultImpl() != null) {
                return IMediaSession$Stub.getDefaultImpl().isShuffleModeEnabledRemoved();
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean isTransportControlEnabled() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (!this.mRemote.transact(5, parcelObtain, parcelObtain2, 0) && IMediaSession$Stub.getDefaultImpl() != null) {
                return IMediaSession$Stub.getDefaultImpl().isTransportControlEnabled();
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void next() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(20, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().next();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void pause() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(18, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().pause();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void play() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(13, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().play();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromMediaId(String str, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(14, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().playFromMediaId(str, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromSearch(String str, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(15, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().playFromSearch(str, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void playFromUri(Uri uri, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (uri != null) {
                parcelObtain.writeInt(1);
                uri.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(16, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().playFromUri(uri, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepare() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(33, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().prepare();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromMediaId(String str, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(34, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().prepareFromMediaId(str, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromSearch(String str, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(35, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().prepareFromSearch(str, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void prepareFromUri(Uri uri, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (uri != null) {
                parcelObtain.writeInt(1);
                uri.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(36, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().prepareFromUri(uri, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void previous() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(21, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().previous();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rate(RatingCompat ratingCompat) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (ratingCompat != null) {
                parcelObtain.writeInt(1);
                ratingCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(25, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().rate(ratingCompat);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rateWithExtras(RatingCompat ratingCompat, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (ratingCompat != null) {
                parcelObtain.writeInt(1);
                ratingCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(51, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().rateWithExtras(ratingCompat, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void registerCallbackListener(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
            if (this.mRemote.transact(3, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().registerCallbackListener(iMediaControllerCallback);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void removeQueueItem(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (mediaDescriptionCompat != null) {
                parcelObtain.writeInt(1);
                mediaDescriptionCompat.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(43, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().removeQueueItem(mediaDescriptionCompat);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void removeQueueItemAt(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(44, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().removeQueueItemAt(i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void rewind() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(23, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().rewind();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void seekTo(long j) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeLong(j);
            if (this.mRemote.transact(24, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().seekTo(j);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void sendCommand(String str, Bundle bundle, MediaSessionCompat$ResultReceiverWrapper mediaSessionCompat$ResultReceiverWrapper) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (mediaSessionCompat$ResultReceiverWrapper != null) {
                parcelObtain.writeInt(1);
                mediaSessionCompat$ResultReceiverWrapper.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(1, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().sendCommand(str, bundle, mediaSessionCompat$ResultReceiverWrapper);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void sendCustomAction(String str, Bundle bundle) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeString(str);
            if (bundle != null) {
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (this.mRemote.transact(26, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().sendCustomAction(str, bundle);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public boolean sendMediaButton(KeyEvent keyEvent) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (keyEvent != null) {
                parcelObtain.writeInt(1);
                keyEvent.writeToParcel(parcelObtain, 0);
            } else {
                parcelObtain.writeInt(0);
            }
            if (!this.mRemote.transact(2, parcelObtain, parcelObtain2, 0) && IMediaSession$Stub.getDefaultImpl() != null) {
                return IMediaSession$Stub.getDefaultImpl().sendMediaButton(keyEvent);
            }
            parcelObtain2.readException();
            return parcelObtain2.readInt() != 0;
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setCaptioningEnabled(boolean z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(z ? 1 : 0);
            if (this.mRemote.transact(46, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setCaptioningEnabled(z);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setPlaybackSpeed(float f) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeFloat(f);
            if (this.mRemote.transact(49, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setPlaybackSpeed(f);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setRepeatMode(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(39, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setRepeatMode(i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setShuffleMode(int i) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(i);
            if (this.mRemote.transact(48, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setShuffleMode(i);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setShuffleModeEnabledRemoved(boolean z) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(z ? 1 : 0);
            if (this.mRemote.transact(40, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setShuffleModeEnabledRemoved(z);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void setVolumeTo(int i, int i2, String str) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeInt(i);
            parcelObtain.writeInt(i2);
            parcelObtain.writeString(str);
            if (this.mRemote.transact(12, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().setVolumeTo(i, i2, str);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void skipToQueueItem(long j) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeLong(j);
            if (this.mRemote.transact(17, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().skipToQueueItem(j);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void stop() throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            if (this.mRemote.transact(19, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().stop();
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // android.support.v4.media.session.IMediaSession
    public void unregisterCallbackListener(IMediaControllerCallback iMediaControllerCallback) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
            parcelObtain.writeStrongBinder(iMediaControllerCallback != null ? iMediaControllerCallback.asBinder() : null);
            if (this.mRemote.transact(4, parcelObtain, parcelObtain2, 0) || IMediaSession$Stub.getDefaultImpl() == null) {
                parcelObtain2.readException();
            } else {
                IMediaSession$Stub.getDefaultImpl().unregisterCallbackListener(iMediaControllerCallback);
            }
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }
}
