package com.iflytek.sparkchain.media.player;

import android.content.Context;
import android.media.AudioManager$OnAudioFocusChangeListener;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.huawei.agconnect.exception.AGCServerException;
import com.iflytek.sparkchain.core.media.player.PcmPlayer$PcmPlayerListener;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.FuncAdapter;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b {
    public static final int BUFFERING = 1;
    public static final int INIT = 0;
    private static final int MIN_SLEEP = 5;
    private static final int MSG_ERROR = 0;
    private static final int MSG_PAUSE = 1;
    private static final int MSG_PERCENT = 3;
    private static final int MSG_RESUME = 2;
    private static final int MSG_STOPED = 4;
    public static final int PAUSED = 3;
    public static final int PLAYING = 2;
    public static final int STOPED = 4;
    private static final String TAG = "PcmPlayer";
    private final int BYTES_OF_PER_SAMPLE;
    private final int FADE_PERIOD;
    private final int FADE_TIME;
    private final float MAX_VOL;
    private final float MIN_VOL;
    private final float PER;
    AudioManager$OnAudioFocusChangeListener afChangeListener;
    private AtomicBoolean isExist;
    private c listener;
    private boolean mAudioFocus;
    private Object mAudioLock;
    private AudioTrack mAudioTrack;
    private com.iflytek.sparkchain.media.record.a mBuffer;
    private int mBufferSize;
    private boolean mBufferingFadingEnable;
    private boolean mChangeListenerFlag;
    private Context mContext;
    private int mCurEndPos;
    private float mCurFadingPeriod;
    private float mCurVol;
    Condition mEndCondition;
    ReentrantLock mEndLock;
    private boolean mFading;
    private boolean mFadingEnable;
    private int mFadingSize;
    private int mPerPlaySize;
    private volatile int mPlaytate;
    private boolean mRequestFocus;
    private int mStreamType;
    private Object mSyncObj;
    private float mTargetVol;
    private b$d mThread;
    private Handler mUihandler;

    public b(Context context, int i, boolean z, boolean z2, boolean z3) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = AGCServerException.UNKNOW_EXCEPTION;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = 1600;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = 0.0f;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = 0.0f;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new b$a(this);
        this.mCurEndPos = 0;
        this.mUihandler = new b$b(this, Looper.getMainLooper());
        this.mContext = context;
        this.mStreamType = i;
        this.mRequestFocus = z;
        this.mFadingEnable = z2;
        this.mBufferingFadingEnable = z3;
    }

    public static /* synthetic */ boolean access$000(b bVar) {
        return bVar.mChangeListenerFlag;
    }

    public static /* synthetic */ boolean access$002(b bVar, boolean z) {
        bVar.mChangeListenerFlag = z;
        return z;
    }

    public static /* synthetic */ void access$100(b bVar) {
        bVar.onPause();
    }

    public static /* synthetic */ AtomicBoolean access$1000(b bVar) {
        return bVar.isExist;
    }

    public static /* synthetic */ void access$1100(b bVar) throws Exception {
        bVar.prepAudioPlayer();
    }

    public static /* synthetic */ boolean access$1200(b bVar) {
        return bVar.mFading;
    }

    public static /* synthetic */ boolean access$1202(b bVar, boolean z) {
        bVar.mFading = z;
        return z;
    }

    public static /* synthetic */ boolean access$1300(b bVar, int i, int i2) {
        return bVar.setState(i, i2);
    }

    public static /* synthetic */ Handler access$1400(b bVar) {
        return bVar.mUihandler;
    }

    public static /* synthetic */ int access$1502(b bVar, int i) {
        bVar.mCurEndPos = i;
        return i;
    }

    public static /* synthetic */ AudioTrack access$1600(b bVar) {
        return bVar.mAudioTrack;
    }

    public static /* synthetic */ AudioTrack access$1602(b bVar, AudioTrack audioTrack) {
        bVar.mAudioTrack = audioTrack;
        return audioTrack;
    }

    public static /* synthetic */ boolean access$1700(b bVar) {
        return bVar.mBufferingFadingEnable;
    }

    public static /* synthetic */ int access$1800(b bVar) {
        return bVar.mFadingSize;
    }

    public static /* synthetic */ float access$1900(b bVar) {
        return bVar.mTargetVol;
    }

    public static /* synthetic */ void access$200(b bVar) {
        bVar.onResume();
    }

    public static /* synthetic */ int access$2000(b bVar) {
        return bVar.mPerPlaySize;
    }

    public static /* synthetic */ b$d access$2102(b bVar, b$d b_d) {
        bVar.mThread = b_d;
        return b_d;
    }

    public static /* synthetic */ void access$2200(b bVar, SpeechError speechError) {
        bVar.onError(speechError);
    }

    public static /* synthetic */ void access$2300(b bVar, int i, int i2) {
        bVar.onPercent(i, i2);
    }

    public static /* synthetic */ void access$2400(b bVar) {
        bVar.onStop();
    }

    public static /* synthetic */ int access$300(b bVar) {
        return bVar.mStreamType;
    }

    public static /* synthetic */ boolean access$400(b bVar) {
        return bVar.mAudioFocus;
    }

    public static /* synthetic */ Context access$500(b bVar) {
        return bVar.mContext;
    }

    public static /* synthetic */ boolean access$600(b bVar) {
        return bVar.mRequestFocus;
    }

    public static /* synthetic */ com.iflytek.sparkchain.media.record.a access$700(b bVar) {
        return bVar.mBuffer;
    }

    public static /* synthetic */ Object access$800(b bVar) {
        return bVar.mSyncObj;
    }

    public static /* synthetic */ int access$900(b bVar) {
        return bVar.mPlaytate;
    }

    public static /* synthetic */ int access$902(b bVar, int i) {
        bVar.mPlaytate = i;
        return i;
    }

    private void createAudio() throws Exception {
        LogUtil.d(TAG, "createAudio start");
        int rate = this.mBuffer.getRate();
        this.mBufferSize = AudioTrack.getMinBufferSize(rate, 2, 2);
        int i = rate / 1000;
        this.mPerPlaySize = i * 100;
        this.mFadingSize = i * 1000;
        if (this.mAudioTrack != null) {
            release();
        }
        LogUtil.d(TAG, "createAudio || mStreamType = " + this.mStreamType + ", buffer size: " + this.mBufferSize);
        this.mAudioTrack = new AudioTrack(this.mStreamType, rate, 2, 2, this.mBufferSize * 2, 1);
        this.mBuffer.setAudioTrackBuffSize(this.mBufferSize * 2);
        int i2 = this.mBufferSize;
        if (i2 == -2 || i2 == -1) {
            throw new Exception();
        }
        LogUtil.d(TAG, "createAudio end");
    }

    private void onError(SpeechError speechError) {
        c cVar = this.listener;
        if (cVar != null) {
            cVar.onError(speechError);
            this.listener = null;
        }
    }

    private void onPause() {
        c cVar = this.listener;
        if (cVar != null) {
            cVar.onPause();
        }
    }

    private void onPercent(int i, int i2) {
        if (this.listener == null || this.mPlaytate == 4) {
            return;
        }
        this.listener.onPercent(i, i2, this.mCurEndPos);
    }

    private void onResume() {
        c cVar = this.listener;
        if (cVar != null) {
            cVar.onResume();
        }
    }

    private void onStop() {
        c cVar = this.listener;
        if (cVar != null) {
            cVar.onStop();
            this.listener = null;
        }
    }

    private void prepAudioPlayer() throws Exception {
        b$d b_d = this.mThread;
        if (this.mAudioTrack == null || !(b_d == null || b_d.a() == this.mStreamType)) {
            LogUtil.d(TAG, "prepAudioPlayer || audiotrack is null or stream type is change.");
            createAudio();
            if (b_d != null) {
                b_d.a(this.mStreamType);
            }
        }
    }

    private boolean setState(int i, int i2) {
        boolean z;
        synchronized (this.mSyncObj) {
            try {
                if (i == this.mPlaytate) {
                    this.mPlaytate = i2;
                    z = true;
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public void fading() {
        if (!this.mFadingEnable) {
            this.mFading = false;
            return;
        }
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(this.mTargetVol - this.mCurVol) < 0.1f) {
                    this.mCurVol = this.mTargetVol;
                    this.mFading = false;
                    LogUtil.d("fading finish");
                } else {
                    this.mCurVol += this.mCurFadingPeriod;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f = this.mCurVol;
        audioTrack.setStereoVolume(f, f);
    }

    public int getState() {
        return this.mPlaytate;
    }

    public boolean pause() {
        if (this.mPlaytate == 4 || this.mPlaytate == 3) {
            return false;
        }
        LogUtil.d("pause start fade out");
        startFadeOut();
        this.mPlaytate = 3;
        return true;
    }

    public boolean play(com.iflytek.sparkchain.media.record.a aVar) {
        boolean z;
        LogUtil.d(TAG, "play mPlaytate= " + this.mPlaytate + ",mAudioFocus= " + this.mAudioFocus);
        synchronized (this.mSyncObj) {
            try {
                z = false;
                if (this.mPlaytate == 4 || this.mPlaytate == 0 || this.mPlaytate == 3 || this.mThread == null) {
                    if (this.mThread == null) {
                        this.mThread = new b$d(this, null);
                        this.mPlaytate = 0;
                    }
                    this.mBuffer = aVar;
                    this.isExist.set(false);
                    this.mThread.start();
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public boolean rePlay(com.iflytek.sparkchain.media.record.a aVar) {
        setState(0);
        return play(aVar);
    }

    public boolean reSetStatus() {
        setState(0);
        return true;
    }

    public void release() {
        synchronized (this.mAudioLock) {
            try {
                AudioTrack audioTrack = this.mAudioTrack;
                if (audioTrack != null) {
                    if (audioTrack.getPlayState() == 3) {
                        this.mAudioTrack.stop();
                    }
                    this.mAudioTrack.release();
                    this.mAudioTrack = null;
                }
                LogUtil.d(TAG, "mAudioTrack released");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean resume() {
        boolean state = setState(3, 2);
        FuncAdapter.Lock(this.mContext, Boolean.valueOf(this.mRequestFocus), this.afChangeListener);
        if (state) {
            LogUtil.d("resume start fade in");
            Message.obtain(this.mUihandler, 2).sendToTarget();
            startFadeIn();
        }
        return state;
    }

    public void setAudioFocus(boolean z) {
        LogUtil.d(TAG, "setAudioFocus " + z);
        this.mAudioFocus = z;
    }

    public void setListener(PcmPlayer$PcmPlayerListener pcmPlayer$PcmPlayerListener) {
        setListener(new b$c(this, pcmPlayer$PcmPlayerListener));
    }

    public void setSilence() {
        LogUtil.d("fading set silence");
        synchronized (this.mSyncObj) {
            try {
                if (Math.abs(0.0f - this.mTargetVol) < 0.1f) {
                    this.mCurVol = 0.0f;
                    this.mFading = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AudioTrack audioTrack = this.mAudioTrack;
        float f = this.mCurVol;
        audioTrack.setStereoVolume(f, f);
    }

    public void setStreamType(int i) {
        LogUtil.d(TAG, "setmStreamType || streamType = " + i);
        this.mStreamType = i;
    }

    public void startFadeIn() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.d("start fade in");
                this.mFading = true;
                this.mTargetVol = 1.0f;
                this.mCurFadingPeriod = 0.1f;
            }
        }
    }

    public void startFadeOut() {
        if (this.mFadingEnable) {
            synchronized (this.mSyncObj) {
                LogUtil.d("start fade out");
                this.mFading = true;
                this.mTargetVol = 0.0f;
                this.mCurFadingPeriod = -0.1f;
            }
        }
    }

    public boolean stop() {
        if (4 != this.mPlaytate) {
            LogUtil.d("stop start fade out");
            startFadeOut();
        }
        synchronized (this.mSyncObj) {
            this.mPlaytate = 4;
        }
        return true;
    }

    public void setListener(c cVar) {
        this.listener = cVar;
    }

    public void setState(int i) {
        this.mPlaytate = i;
    }

    public b(Context context) {
        this.mAudioTrack = null;
        this.mBuffer = null;
        this.mContext = null;
        this.mThread = null;
        this.listener = null;
        this.mPlaytate = 0;
        this.mAudioFocus = true;
        this.mStreamType = 3;
        this.mRequestFocus = false;
        this.mChangeListenerFlag = false;
        this.mAudioLock = new Object();
        this.mSyncObj = this;
        this.BYTES_OF_PER_SAMPLE = 2;
        this.FADE_TIME = AGCServerException.UNKNOW_EXCEPTION;
        this.FADE_PERIOD = 50;
        this.mPerPlaySize = 1600;
        this.MAX_VOL = 1.0f;
        this.MIN_VOL = 0.0f;
        this.PER = 0.1f;
        this.mFadingSize = 16000;
        this.mCurVol = 0.0f;
        this.mTargetVol = 1.0f;
        this.mCurFadingPeriod = 0.1f;
        this.mFading = false;
        this.isExist = new AtomicBoolean(true);
        this.mBufferingFadingEnable = false;
        this.mFadingEnable = false;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.mEndLock = reentrantLock;
        this.mEndCondition = reentrantLock.newCondition();
        this.afChangeListener = new b$a(this);
        this.mCurEndPos = 0;
        this.mUihandler = new b$b(this, Looper.getMainLooper());
        this.mContext = context;
    }
}
