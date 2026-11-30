package com.iflytek.sparkchain.media.player;

import android.media.AudioTrack;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimplePlayer {
    private static final int MIN_SLEEP = 5;
    public static final int STATE_MSG_ID = 16;
    private static final String TAG = "AudioPlayer";
    private c listener;
    private a mAudioParam;
    private AudioTrack mAudioTrack;
    private byte[] mData;
    private SimplePlayer$PlayAudioThread mPlayAudioThread;
    private SimplePlayer$PlayerListener oldListener;
    private boolean mBReady = false;
    private Object mSyncObj = this;
    private boolean mThreadExitFlag = false;
    private int mPrimePlaySize = 0;
    private int mPlayOffset = 0;
    private int mPlayState = 0;

    public SimplePlayer(c cVar, a aVar) {
        setListener(cVar);
        setAudioParam(aVar);
    }

    public static /* synthetic */ SimplePlayer$PlayerListener access$100(SimplePlayer simplePlayer) {
        return simplePlayer.oldListener;
    }

    public static /* synthetic */ Object access$200(SimplePlayer simplePlayer) {
        return simplePlayer.mSyncObj;
    }

    public static /* synthetic */ int access$300(SimplePlayer simplePlayer) {
        return simplePlayer.mPlayState;
    }

    public static /* synthetic */ int access$302(SimplePlayer simplePlayer, int i) {
        simplePlayer.mPlayState = i;
        return i;
    }

    public static /* synthetic */ boolean access$400(SimplePlayer simplePlayer) {
        return simplePlayer.mThreadExitFlag;
    }

    public static /* synthetic */ AudioTrack access$500(SimplePlayer simplePlayer) {
        return simplePlayer.mAudioTrack;
    }

    public static /* synthetic */ AudioTrack access$502(SimplePlayer simplePlayer, AudioTrack audioTrack) {
        simplePlayer.mAudioTrack = audioTrack;
        return audioTrack;
    }

    public static /* synthetic */ byte[] access$600(SimplePlayer simplePlayer) {
        return simplePlayer.mData;
    }

    public static /* synthetic */ int access$700(SimplePlayer simplePlayer) {
        return simplePlayer.mPlayOffset;
    }

    public static /* synthetic */ int access$712(SimplePlayer simplePlayer, int i) {
        int i2 = simplePlayer.mPlayOffset + i;
        simplePlayer.mPlayOffset = i2;
        return i2;
    }

    public static /* synthetic */ int access$800(SimplePlayer simplePlayer) {
        return simplePlayer.mPrimePlaySize;
    }

    private void createAudioTrack() throws Exception {
        a aVar = this.mAudioParam;
        int minBufferSize = AudioTrack.getMinBufferSize(aVar.a, aVar.b, aVar.c);
        this.mPrimePlaySize = minBufferSize * 2;
        a aVar2 = this.mAudioParam;
        this.mAudioTrack = new AudioTrack(3, aVar2.a, aVar2.b, aVar2.c, minBufferSize, 1);
    }

    private void releaseAudioTrack() {
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack != null) {
            audioTrack.stop();
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
    }

    private boolean setPlayState(int i) {
        synchronized (this.mSyncObj) {
            this.mPlayState = i;
        }
        return true;
    }

    private void startThread() {
        if (this.mPlayAudioThread == null) {
            this.mThreadExitFlag = false;
            SimplePlayer$PlayAudioThread simplePlayer$PlayAudioThread = new SimplePlayer$PlayAudioThread(this, null);
            this.mPlayAudioThread = simplePlayer$PlayAudioThread;
            simplePlayer$PlayAudioThread.start();
        }
    }

    private void stopThread() {
        if (this.mPlayAudioThread != null) {
            this.mThreadExitFlag = true;
            this.mPlayAudioThread = null;
        }
    }

    public void onPlayComplete() {
        this.mPlayAudioThread = null;
        if (this.mPlayState != 3) {
            setPlayState(1);
            SimplePlayer$PlayerListener simplePlayer$PlayerListener = this.oldListener;
            if (simplePlayer$PlayerListener != null) {
                simplePlayer$PlayerListener.onCompleted();
            }
        }
    }

    public boolean pause() {
        if (!this.mBReady) {
            return false;
        }
        if (this.mPlayState != 2) {
            return true;
        }
        setPlayState(3);
        stopThread();
        return true;
    }

    public boolean play() {
        if (!this.mBReady) {
            return false;
        }
        int i = this.mPlayState;
        if (i != 1) {
            if (i == 3) {
            }
            return true;
        }
        this.mPlayOffset = 0;
        setPlayState(2);
        startThread();
        return true;
    }

    public boolean prepare() {
        if (this.mData != null && this.mAudioParam != null) {
            if (this.mBReady) {
                return true;
            }
            try {
                createAudioTrack();
                this.mBReady = true;
                setPlayState(1);
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean release() {
        stop();
        releaseAudioTrack();
        this.mBReady = false;
        setPlayState(0);
        return true;
    }

    public boolean resume() {
        return true;
    }

    public void setAudioParam(a aVar) {
        this.mAudioParam = aVar;
    }

    public void setDataSource(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        this.mData = bArr;
    }

    public void setListener(SimplePlayer$PlayerListener simplePlayer$PlayerListener) {
        this.oldListener = simplePlayer$PlayerListener;
    }

    public boolean stop() {
        if (!this.mBReady) {
            return false;
        }
        setPlayState(1);
        stopThread();
        return true;
    }

    public void setListener(c cVar) {
        this.listener = cVar;
    }

    @Deprecated
    public SimplePlayer(SimplePlayer$PlayerListener simplePlayer$PlayerListener, a aVar) {
        this.oldListener = simplePlayer$PlayerListener;
        setAudioParam(aVar);
    }

    public SimplePlayer(c cVar) {
        setListener(cVar);
    }

    @Deprecated
    public SimplePlayer(SimplePlayer$PlayerListener simplePlayer$PlayerListener) {
        this.oldListener = simplePlayer$PlayerListener;
    }
}
