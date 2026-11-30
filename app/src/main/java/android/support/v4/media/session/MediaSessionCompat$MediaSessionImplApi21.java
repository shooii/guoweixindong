package android.support.v4.media.session;

import android.app.PendingIntent;
import android.content.Context;
import android.media.AudioAttributes$Builder;
import android.media.MediaMetadata;
import android.media.session.MediaSession;
import android.media.session.MediaSession$QueueItem;
import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteCallbackList;
import android.support.v4.media.MediaMetadataCompat;
import android.util.Log;
import defpackage.de5;
import defpackage.e95;
import defpackage.yu2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MediaSessionCompat$MediaSessionImplApi21 implements MediaSessionCompat$MediaSessionImpl {
    MediaSessionCompat$Callback mCallback;
    boolean mCaptioningEnabled;
    MediaMetadataCompat mMetadata;
    PlaybackStateCompat mPlaybackState;
    List<MediaSessionCompat$QueueItem> mQueue;
    int mRatingType;
    MediaSessionCompat$RegistrationCallbackHandler mRegistrationCallbackHandler;
    yu2 mRemoteUserInfo;
    int mRepeatMode;
    final MediaSession mSessionFwk;
    Bundle mSessionInfo;
    int mShuffleMode;
    final MediaSessionCompat$Token mToken;
    final Object mLock = new Object();
    boolean mDestroyed = false;
    final RemoteCallbackList<IMediaControllerCallback> mExtraControllerCallbacks = new RemoteCallbackList<>();

    public MediaSessionCompat$MediaSessionImplApi21(Object obj) {
        if (!(obj instanceof MediaSession)) {
            xm5.a("mediaSession is not a valid MediaSession object");
            throw null;
        }
        MediaSession mediaSession = (MediaSession) obj;
        this.mSessionFwk = mediaSession;
        this.mToken = new MediaSessionCompat$Token(mediaSession.getSessionToken(), new MediaSessionCompat$MediaSessionImplApi21$ExtraSession(this));
        this.mSessionInfo = null;
        setFlags(3);
    }

    public MediaSession createFwkMediaSession(Context context, String str, Bundle bundle) {
        return new MediaSession(context, str);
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
        try {
            return (String) this.mSessionFwk.getClass().getMethod("getCallingPackage", null).invoke(this.mSessionFwk, null);
        } catch (Exception e) {
            Log.e("MediaSessionCompat", "Cannot execute MediaSession.getCallingPackage()", e);
            return null;
        }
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
        return this.mSessionFwk;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public PlaybackStateCompat getPlaybackState() {
        return this.mPlaybackState;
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
        return this.mSessionFwk.isActive();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void release() {
        this.mDestroyed = true;
        this.mExtraControllerCallbacks.kill();
        this.mSessionFwk.setCallback(null);
        this.mSessionFwk.release();
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void sendSessionEvent(String str, Bundle bundle) {
        this.mSessionFwk.sendSessionEvent(str, bundle);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setActive(boolean z) {
        this.mSessionFwk.setActive(z);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCallback(MediaSessionCompat$Callback mediaSessionCompat$Callback, Handler handler) {
        synchronized (this.mLock) {
            try {
                this.mCallback = mediaSessionCompat$Callback;
                this.mSessionFwk.setCallback(mediaSessionCompat$Callback == null ? null : mediaSessionCompat$Callback.mCallbackFwk, handler);
                if (mediaSessionCompat$Callback != null) {
                    mediaSessionCompat$Callback.setSessionImpl(this, handler);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:501)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:382)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:91)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCaptioningEnabled(boolean r4) {
        /*
            r3 = this;
            boolean r0 = r3.mCaptioningEnabled
            if (r0 == r4) goto L2b
            r3.mCaptioningEnabled = r4
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mExtraControllerCallbacks     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + (-1)
        L11:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mExtraControllerCallbacks
            if (r1 < 0) goto L24
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L1f
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L1f
            r2.onCaptioningEnabledChanged(r4)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            goto L21
        L1f:
            r3 = move-exception
            goto L29
        L21:
            int r1 = r1 + (-1)
            goto L11
        L24:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            goto L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r3
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21.setCaptioningEnabled(boolean):void");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setCurrentControllerInfo(yu2 yu2Var) {
        synchronized (this.mLock) {
            this.mRemoteUserInfo = yu2Var;
        }
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setExtras(Bundle bundle) {
        this.mSessionFwk.setExtras(bundle);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setFlags(int i) {
        this.mSessionFwk.setFlags(i | 3);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setMediaButtonReceiver(PendingIntent pendingIntent) {
        this.mSessionFwk.setMediaButtonReceiver(pendingIntent);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setMetadata(MediaMetadataCompat mediaMetadataCompat) {
        this.mMetadata = mediaMetadataCompat;
        this.mSessionFwk.setMetadata(mediaMetadataCompat == null ? null : (MediaMetadata) mediaMetadataCompat.getMediaMetadata());
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:501)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:382)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:91)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackState(android.support.v4.media.session.PlaybackStateCompat r4) {
        /*
            r3 = this;
            r3.mPlaybackState = r4
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mExtraControllerCallbacks     // Catch: java.lang.Throwable -> L1b
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L1b
            int r1 = r1 + (-1)
        Ld:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mExtraControllerCallbacks
            if (r1 < 0) goto L20
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L1b
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L1b
            r2.onPlaybackStateChanged(r4)     // Catch: java.lang.Throwable -> L1b android.os.RemoteException -> L1d
            goto L1d
        L1b:
            r3 = move-exception
            goto L34
        L1d:
            int r1 = r1 + (-1)
            goto Ld
        L20:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            android.media.session.MediaSession r3 = r3.mSessionFwk
            if (r4 != 0) goto L2a
            r4 = 0
            goto L30
        L2a:
            java.lang.Object r4 = r4.getPlaybackState()
            android.media.session.PlaybackState r4 = (android.media.session.PlaybackState) r4
        L30:
            r3.setPlaybackState(r4)
            return
        L34:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21.setPlaybackState(android.support.v4.media.session.PlaybackStateCompat):void");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackToLocal(int i) {
        AudioAttributes$Builder audioAttributes$Builder = new AudioAttributes$Builder();
        audioAttributes$Builder.setLegacyStreamType(i);
        this.mSessionFwk.setPlaybackToLocal(audioAttributes$Builder.build());
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setPlaybackToRemote(de5 de5Var) {
        throw null;
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setQueue(List<MediaSessionCompat$QueueItem> list) {
        this.mQueue = list;
        if (list == null) {
            this.mSessionFwk.setQueue(null);
            return;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<MediaSessionCompat$QueueItem> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((MediaSession$QueueItem) it.next().getQueueItem());
        }
        this.mSessionFwk.setQueue(arrayList);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setQueueTitle(CharSequence charSequence) {
        this.mSessionFwk.setQueueTitle(charSequence);
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRatingType(int i) {
        this.mRatingType = i;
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

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:501)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:382)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:91)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setRepeatMode(int r4) {
        /*
            r3 = this;
            int r0 = r3.mRepeatMode
            if (r0 == r4) goto L2b
            r3.mRepeatMode = r4
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mExtraControllerCallbacks     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + (-1)
        L11:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mExtraControllerCallbacks
            if (r1 < 0) goto L24
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L1f
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L1f
            r2.onRepeatModeChanged(r4)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            goto L21
        L1f:
            r3 = move-exception
            goto L29
        L21:
            int r1 = r1 + (-1)
            goto L11
        L24:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            goto L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r3
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21.setRepeatMode(int):void");
    }

    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setSessionActivity(PendingIntent pendingIntent) {
        this.mSessionFwk.setSessionActivity(pendingIntent);
    }

    /*  JADX ERROR: NullPointerException in pass: BlockProcessor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.nodes.BlockNode.getPredecessors()" because "to" is null
        	at jadx.core.dex.visitors.blocks.BlockSplitter.connect(BlockSplitter.java:159)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectSplittersAndHandlers(BlockExceptionHandler.java:501)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.wrapBlocksWithTryCatch(BlockExceptionHandler.java:382)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.connectExcHandlers(BlockExceptionHandler.java:91)
        	at jadx.core.dex.visitors.blocks.BlockExceptionHandler.process(BlockExceptionHandler.java:62)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.independentBlockTreeMod(BlockProcessor.java:422)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:57)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    @Override // android.support.v4.media.session.MediaSessionCompat$MediaSessionImpl
    public void setShuffleMode(int r4) {
        /*
            r3 = this;
            int r0 = r3.mShuffleMode
            if (r0 == r4) goto L2b
            r3.mShuffleMode = r4
            java.lang.Object r0 = r3.mLock
            monitor-enter(r0)
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r1 = r3.mExtraControllerCallbacks     // Catch: java.lang.Throwable -> L1f
            int r1 = r1.beginBroadcast()     // Catch: java.lang.Throwable -> L1f
            int r1 = r1 + (-1)
        L11:
            android.os.RemoteCallbackList<android.support.v4.media.session.IMediaControllerCallback> r2 = r3.mExtraControllerCallbacks
            if (r1 < 0) goto L24
            android.os.IInterface r2 = r2.getBroadcastItem(r1)     // Catch: java.lang.Throwable -> L1f
            android.support.v4.media.session.IMediaControllerCallback r2 = (android.support.v4.media.session.IMediaControllerCallback) r2     // Catch: java.lang.Throwable -> L1f
            r2.onShuffleModeChanged(r4)     // Catch: java.lang.Throwable -> L1f android.os.RemoteException -> L21
            goto L21
        L1f:
            r3 = move-exception
            goto L29
        L21:
            int r1 = r1 + (-1)
            goto L11
        L24:
            r2.finishBroadcast()     // Catch: java.lang.Throwable -> L1f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            goto L2b
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1f
            throw r3
        L2b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: android.support.v4.media.session.MediaSessionCompat$MediaSessionImplApi21.setShuffleMode(int):void");
    }

    public MediaSessionCompat$MediaSessionImplApi21(Context context, String str, e95 e95Var, Bundle bundle) {
        MediaSession mediaSessionCreateFwkMediaSession = createFwkMediaSession(context, str, bundle);
        this.mSessionFwk = mediaSessionCreateFwkMediaSession;
        this.mToken = new MediaSessionCompat$Token(mediaSessionCreateFwkMediaSession.getSessionToken(), new MediaSessionCompat$MediaSessionImplApi21$ExtraSession(this), e95Var);
        this.mSessionInfo = bundle;
        setFlags(3);
    }
}
