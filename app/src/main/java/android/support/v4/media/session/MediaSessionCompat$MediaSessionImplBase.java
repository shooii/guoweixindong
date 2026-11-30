package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.AudioManager;
import android.media.RemoteControlClient;
import android.media.RemoteControlClient$MetadataEditor;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.MediaMetadataCompat$Builder;
import android.text.TextUtils;
import defpackage.de5;
import defpackage.de5$a;
import defpackage.e95;
import defpackage.yu2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplBase implements MediaSessionCompat$MediaSessionImpl {
    static final int RCC_PLAYSTATE_NONE = 0;
    final AudioManager mAudioManager;
    volatile MediaSessionCompat$Callback mCallback;
    boolean mCaptioningEnabled;
    private final Context mContext;
    Bundle mExtras;
    private MediaSessionCompat$MediaSessionImplBase$MessageHandler mHandler;
    int mLocalStream;
    private final ComponentName mMediaButtonReceiverComponentName;
    private final PendingIntent mMediaButtonReceiverIntent;
    MediaMetadataCompat mMetadata;
    final String mPackageName;
    List<MediaSessionCompat$QueueItem> mQueue;
    CharSequence mQueueTitle;
    int mRatingType;
    final RemoteControlClient mRcc;
    MediaSessionCompat$RegistrationCallbackHandler mRegistrationCallbackHandler;
    private yu2 mRemoteUserInfo;
    int mRepeatMode;
    PendingIntent mSessionActivity;
    final Bundle mSessionInfo;
    int mShuffleMode;
    PlaybackStateCompat mState;
    private final MediaSessionCompat$MediaSessionImplBase$MediaSessionStub mStub;
    final String mTag;
    private final MediaSessionCompat$Token mToken;
    de5 mVolumeProvider;
    int mVolumeType;
    final Object mLock = new Object();
    final RemoteCallbackList<IMediaControllerCallback> mControllerCallbacks = new RemoteCallbackList<>();
    boolean mDestroyed = false;
    boolean mIsActive = false;
    int mFlags = 3;
    private de5$a mVolumeCallback = new MediaSessionCompat$MediaSessionImplBase$1(this);

    public MediaSessionCompat$MediaSessionImplBase(Context context, String str, ComponentName componentName, PendingIntent pendingIntent, e95 e95Var, Bundle bundle) {
        if (componentName == null) {
            xm5.a("MediaButtonReceiver component may not be null");
            throw null;
        }
        this.mContext = context;
        this.mPackageName = context.getPackageName();
        this.mSessionInfo = bundle;
        this.mAudioManager = (AudioManager) context.getSystemService("audio");
        this.mTag = str;
        this.mMediaButtonReceiverComponentName = componentName;
        this.mMediaButtonReceiverIntent = pendingIntent;
        MediaSessionCompat$MediaSessionImplBase$MediaSessionStub mediaSessionCompat$MediaSessionImplBase$MediaSessionStub = new MediaSessionCompat$MediaSessionImplBase$MediaSessionStub(this);
        this.mStub = mediaSessionCompat$MediaSessionImplBase$MediaSessionStub;
        this.mToken = new MediaSessionCompat$Token(mediaSessionCompat$MediaSessionImplBase$MediaSessionStub, null, e95Var);
        this.mRatingType = 0;
        this.mVolumeType = 1;
        this.mLocalStream = 3;
        this.mRcc = new RemoteControlClient(pendingIntent);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendCaptioningEnabled(boolean r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onCaptioningEnabledChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendCaptioningEnabled(boolean):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendEvent(java.lang.String r4, android.os.Bundle r5) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onEvent(r4, r5)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendEvent(java.lang.String, android.os.Bundle):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendExtras(android.os.Bundle r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onExtrasChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendExtras(android.os.Bundle):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendMetadata(android.support.v4.media.MediaMetadataCompat r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onMetadataChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendMetadata(android.support.v4.media.MediaMetadataCompat):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendQueue(java.util.List<android.support.v4.media.session.MediaSessionCompat$QueueItem> r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onQueueChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendQueue(java.util.List):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendQueueTitle(java.lang.CharSequence r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onQueueTitleChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendQueueTitle(java.lang.CharSequence):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendRepeatMode(int r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onRepeatModeChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendRepeatMode(int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendSessionDestroyed() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onSessionDestroyed()     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L28
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r3 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            r3.kill()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L28:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendSessionDestroyed():void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendShuffleMode(int r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onShuffleModeChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendShuffleMode(int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    private void sendState(android.support.v4.media.session.PlaybackStateCompat r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onPlaybackStateChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendState(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    public void adjustVolume(int i, int i2) {
        if (this.mVolumeType == 2) {
            return;
        }
        this.mAudioManager.adjustStreamVolume(this.mLocalStream, i, i2);
    }

    public RemoteControlClient$MetadataEditor buildRccMetadata(Bundle bundle) {
        RemoteControlClient$MetadataEditor remoteControlClient$MetadataEditorEditMetadata = this.mRcc.editMetadata(true);
        if (bundle != null) {
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_ART)) {
                Bitmap bitmapCopy = (Bitmap) bundle.getParcelable(MediaMetadataCompat.METADATA_KEY_ART);
                if (bitmapCopy != null) {
                    bitmapCopy = bitmapCopy.copy(bitmapCopy.getConfig(), false);
                }
                remoteControlClient$MetadataEditorEditMetadata.putBitmap(100, bitmapCopy);
            } else if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_ALBUM_ART)) {
                Bitmap bitmapCopy2 = (Bitmap) bundle.getParcelable(MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
                if (bitmapCopy2 != null) {
                    bitmapCopy2 = bitmapCopy2.copy(bitmapCopy2.getConfig(), false);
                }
                remoteControlClient$MetadataEditorEditMetadata.putBitmap(100, bitmapCopy2);
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_ALBUM)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(1, bundle.getString(MediaMetadataCompat.METADATA_KEY_ALBUM));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(13, bundle.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ARTIST));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_ARTIST)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(2, bundle.getString(MediaMetadataCompat.METADATA_KEY_ARTIST));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_AUTHOR)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(3, bundle.getString(MediaMetadataCompat.METADATA_KEY_AUTHOR));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_COMPILATION)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(15, bundle.getString(MediaMetadataCompat.METADATA_KEY_COMPILATION));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_COMPOSER)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(4, bundle.getString(MediaMetadataCompat.METADATA_KEY_COMPOSER));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_DATE)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(5, bundle.getString(MediaMetadataCompat.METADATA_KEY_DATE));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_DISC_NUMBER)) {
                remoteControlClient$MetadataEditorEditMetadata.putLong(14, bundle.getLong(MediaMetadataCompat.METADATA_KEY_DISC_NUMBER));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_DURATION)) {
                remoteControlClient$MetadataEditorEditMetadata.putLong(9, bundle.getLong(MediaMetadataCompat.METADATA_KEY_DURATION));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_GENRE)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(6, bundle.getString(MediaMetadataCompat.METADATA_KEY_GENRE));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_TITLE)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(7, bundle.getString(MediaMetadataCompat.METADATA_KEY_TITLE));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_TRACK_NUMBER)) {
                remoteControlClient$MetadataEditorEditMetadata.putLong(0, bundle.getLong(MediaMetadataCompat.METADATA_KEY_TRACK_NUMBER));
            }
            if (bundle.containsKey(MediaMetadataCompat.METADATA_KEY_WRITER)) {
                remoteControlClient$MetadataEditorEditMetadata.putString(11, bundle.getString(MediaMetadataCompat.METADATA_KEY_WRITER));
            }
        }
        return remoteControlClient$MetadataEditorEditMetadata;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public MediaSessionCompat$Callback getCallback() {
        MediaSessionCompat$Callback mediaSessionCompat$Callback;
        synchronized (this.mLock) {
            mediaSessionCompat$Callback = this.mCallback;
        }
        return mediaSessionCompat$Callback;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public String getCallingPackage() {
        return null;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public yu2 getCurrentControllerInfo() {
        yu2 yu2Var;
        synchronized (this.mLock) {
            yu2Var = this.mRemoteUserInfo;
        }
        return yu2Var;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public Object getMediaSession() {
        return null;
    }

    public String getPackageNameForUid(int i) {
        String nameForUid = this.mContext.getPackageManager().getNameForUid(i);
        return TextUtils.isEmpty(nameForUid) ? "android.media.session.MediaController" : nameForUid;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public PlaybackStateCompat getPlaybackState() {
        PlaybackStateCompat playbackStateCompat;
        synchronized (this.mLock) {
            playbackStateCompat = this.mState;
        }
        return playbackStateCompat;
    }

    public int getRccStateFromState(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
            case 8:
                return 8;
            case 7:
                return 9;
            case 9:
                return 7;
            case 10:
            case 11:
                return 6;
            default:
                return -1;
        }
    }

    public int getRccTransportControlFlagsFromActions(long j) {
        int i = (1 & j) != 0 ? 32 : 0;
        if ((2 & j) != 0) {
            i |= 16;
        }
        if ((4 & j) != 0) {
            i |= 4;
        }
        if ((8 & j) != 0) {
            i |= 2;
        }
        if ((16 & j) != 0) {
            i |= 1;
        }
        if ((32 & j) != 0) {
            i |= 128;
        }
        if ((64 & j) != 0) {
            i |= 64;
        }
        return (j & 512) != 0 ? i | 8 : i;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public Object getRemoteControlClient() {
        return null;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public MediaSessionCompat$Token getSessionToken() {
        return this.mToken;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public boolean isActive() {
        return this.mIsActive;
    }

    public void postToHandler(int i, int i2, int i3, Object obj, Bundle bundle) {
        synchronized (this.mLock) {
            try {
                MediaSessionCompat$MediaSessionImplBase$MessageHandler mediaSessionCompat$MediaSessionImplBase$MessageHandler = this.mHandler;
                if (mediaSessionCompat$MediaSessionImplBase$MessageHandler != null) {
                    Message messageObtainMessage = mediaSessionCompat$MediaSessionImplBase$MessageHandler.obtainMessage(i, i2, i3, obj);
                    Bundle bundle2 = new Bundle();
                    int callingUid = Binder.getCallingUid();
                    bundle2.putInt("data_calling_uid", callingUid);
                    bundle2.putString("data_calling_pkg", getPackageNameForUid(callingUid));
                    int callingPid = Binder.getCallingPid();
                    if (callingPid > 0) {
                        bundle2.putInt("data_calling_pid", callingPid);
                    } else {
                        bundle2.putInt("data_calling_pid", -1);
                    }
                    if (bundle != null) {
                        bundle2.putBundle("data_extras", bundle);
                    }
                    messageObtainMessage.setData(bundle2);
                    messageObtainMessage.sendToTarget();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void registerMediaButtonEventReceiver(PendingIntent pendingIntent, ComponentName componentName) {
        this.mAudioManager.registerMediaButtonEventReceiver(componentName);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void release() {
        this.mIsActive = false;
        this.mDestroyed = true;
        updateMbrAndRcc();
        sendSessionDestroyed();
        setCallback(null, null);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void sendSessionEvent(String str, Bundle bundle) {
        sendEvent(str, bundle);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException
        */
    public void sendVolumeInfoChanged(android.support.v4.media.session.ParcelableVolumeInfo r4) {
        /*
            r3 = this;
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mControllerCallbacks     // Catch: java.lang.Throwable -> L19
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L19
            int r1 = r1 + (-1)
        Lb:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mControllerCallbacks
            if (r1 < 0) goto L1e
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L19
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L19
            r2.onVolumeInfoChanged(r4)     // Catch: java.lang.Throwable -> L19 android.os.RemoteException -> L1b
            goto L1b
        L19:
            r3 = move-exception
            goto L23
        L1b:
            int r1 = r1 + (-1)
            goto Lb
        L1e:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L19
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            return
        L23:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplBase.sendVolumeInfoChanged(android.support.v4.media.session.ParcelableVolumeInfo):void");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setActive(boolean z) {
        if (z == this.mIsActive) {
            return;
        }
        this.mIsActive = z;
        updateMbrAndRcc();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCallback(MediaSessionCompat$Callback mediaSessionCompat$Callback, Handler handler) {
        synchronized (this.mLock) {
            try {
                MediaSessionCompat$MediaSessionImplBase$MessageHandler mediaSessionCompat$MediaSessionImplBase$MessageHandler = this.mHandler;
                if (mediaSessionCompat$MediaSessionImplBase$MessageHandler != null) {
                    mediaSessionCompat$MediaSessionImplBase$MessageHandler.removeCallbacksAndMessages(null);
                }
                this.mHandler = (mediaSessionCompat$Callback == null || handler == null) ? null : new MediaSessionCompat$MediaSessionImplBase$MessageHandler(this, handler.getLooper());
                if (this.mCallback != mediaSessionCompat$Callback && this.mCallback != null) {
                    this.mCallback.setSessionImpl(null, null);
                }
                this.mCallback = mediaSessionCompat$Callback;
                if (this.mCallback != null) {
                    this.mCallback.setSessionImpl(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCaptioningEnabled(boolean z) {
        if (this.mCaptioningEnabled != z) {
            this.mCaptioningEnabled = z;
            sendCaptioningEnabled(z);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCurrentControllerInfo(yu2 yu2Var) {
        synchronized (this.mLock) {
            this.mRemoteUserInfo = yu2Var;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setExtras(Bundle bundle) {
        this.mExtras = bundle;
        sendExtras(bundle);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setFlags(int i) {
        synchronized (this.mLock) {
            this.mFlags = i | 3;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat != null) {
            mediaMetadataCompat = new MediaMetadataCompat$Builder(mediaMetadataCompat, MediaSessionCompat.sMaxBitmapSize).build();
        }
        synchronized (this.mLock) {
            this.mMetadata = mediaMetadataCompat;
        }
        sendMetadata(mediaMetadataCompat);
        if (this.mIsActive) {
            buildRccMetadata(mediaMetadataCompat == null ? null : mediaMetadataCompat.getBundle()).apply();
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackState(PlaybackStateCompat playbackStateCompat) {
        synchronized (this.mLock) {
            this.mState = playbackStateCompat;
        }
        sendState(playbackStateCompat);
        if (this.mIsActive) {
            if (playbackStateCompat == null) {
                this.mRcc.setPlaybackState(0);
                this.mRcc.setTransportControlFlags(0);
            } else {
                setRccState(playbackStateCompat);
                this.mRcc.setTransportControlFlags(getRccTransportControlFlagsFromActions(playbackStateCompat.getActions()));
            }
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackToLocal(int i) {
        this.mLocalStream = i;
        this.mVolumeType = 1;
        int i2 = this.mVolumeType;
        int i3 = this.mLocalStream;
        sendVolumeInfoChanged(new ParcelableVolumeInfo(i2, i3, 2, this.mAudioManager.getStreamMaxVolume(i3), this.mAudioManager.getStreamVolume(this.mLocalStream)));
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackToRemote(de5 de5Var) {
        throw new IllegalArgumentException("volumeProvider may not be null");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setQueue(List<MediaSessionCompat$QueueItem> list) {
        this.mQueue = list;
        sendQueue(list);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setQueueTitle(CharSequence charSequence) {
        this.mQueueTitle = charSequence;
        sendQueueTitle(charSequence);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRatingType(int i) {
        this.mRatingType = i;
    }

    public void setRccState(PlaybackStateCompat playbackStateCompat) {
        this.mRcc.setPlaybackState(getRccStateFromState(playbackStateCompat.getState()));
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRegistrationCallback(MediaSessionCompat$RegistrationCallback mediaSessionCompat$RegistrationCallback, Handler handler) {
        synchronized (this.mLock) {
            try {
                MediaSessionCompat$RegistrationCallbackHandler mediaSessionCompat$RegistrationCallbackHandler = this.mRegistrationCallbackHandler;
                if (mediaSessionCompat$RegistrationCallbackHandler != null) {
                    mediaSessionCompat$RegistrationCallbackHandler.removeCallbacksAndMessages(null);
                }
                if (mediaSessionCompat$RegistrationCallback != null) {
                    this.mRegistrationCallbackHandler = new MediaSessionCompat$RegistrationCallbackHandler(handler.getLooper(), mediaSessionCompat$RegistrationCallback);
                } else {
                    this.mRegistrationCallbackHandler = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRepeatMode(int i) {
        if (this.mRepeatMode != i) {
            this.mRepeatMode = i;
            sendRepeatMode(i);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setSessionActivity(PendingIntent pendingIntent) {
        synchronized (this.mLock) {
            this.mSessionActivity = pendingIntent;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setShuffleMode(int i) {
        if (this.mShuffleMode != i) {
            this.mShuffleMode = i;
            sendShuffleMode(i);
        }
    }

    public void setVolumeTo(int i, int i2) {
        if (this.mVolumeType == 2) {
            return;
        }
        this.mAudioManager.setStreamVolume(this.mLocalStream, i, i2);
    }

    public void unregisterMediaButtonEventReceiver(PendingIntent pendingIntent, ComponentName componentName) {
        this.mAudioManager.unregisterMediaButtonEventReceiver(componentName);
    }

    public void updateMbrAndRcc() {
        boolean z = this.mIsActive;
        PendingIntent pendingIntent = this.mMediaButtonReceiverIntent;
        if (!z) {
            unregisterMediaButtonEventReceiver(pendingIntent, this.mMediaButtonReceiverComponentName);
            this.mRcc.setPlaybackState(0);
            this.mAudioManager.unregisterRemoteControlClient(this.mRcc);
        } else {
            registerMediaButtonEventReceiver(pendingIntent, this.mMediaButtonReceiverComponentName);
            this.mAudioManager.registerRemoteControlClient(this.mRcc);
            setMetadata(this.mMetadata);
            setPlaybackState(this.mState);
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setMediaButtonReceiver(PendingIntent pendingIntent) {
    }
}
