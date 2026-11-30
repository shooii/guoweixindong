package com.tencent.liteav.audio;

import android.text.TextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::manager")
public class TXAudioEffectManagerImpl implements TXAudioEffectManager {
    private static final int EFFECT_PLAYER_ID_TYPE = 2;
    private static final String TAG = "TXAudioEffectManagerImpl";
    private List<Integer> mEffectIdList = new ArrayList();
    private final TXAudioEffectManagerImpl$MusicPlayObserver mMusicPlayObserver;
    private final TXAudioEffectManagerImpl$MusicPreloadObserver mMusicPreloadObserver;
    private long mNativeAudioEffectMgr;

    public TXAudioEffectManagerImpl(long j) {
        this.mNativeAudioEffectMgr = 0L;
        TXAudioEffectManagerImpl$MusicPlayObserver tXAudioEffectManagerImpl$MusicPlayObserver = new TXAudioEffectManagerImpl$MusicPlayObserver();
        this.mMusicPlayObserver = tXAudioEffectManagerImpl$MusicPlayObserver;
        TXAudioEffectManagerImpl$MusicPreloadObserver tXAudioEffectManagerImpl$MusicPreloadObserver = new TXAudioEffectManagerImpl$MusicPreloadObserver();
        this.mMusicPreloadObserver = tXAudioEffectManagerImpl$MusicPreloadObserver;
        this.mNativeAudioEffectMgr = j;
        if (j != 0) {
            nativeSetMusicObserver(j, tXAudioEffectManagerImpl$MusicPlayObserver);
            nativeSetPreloadObserver(this.mNativeAudioEffectMgr, tXAudioEffectManagerImpl$MusicPreloadObserver);
        }
    }

    private static long convertToEffectId(int i) {
        return 8589934592L | ((long) i);
    }

    private static native void nativeDestroy(long j);

    private static native void nativeEnableVoiceEarMonitor(long j, boolean z);

    private static native long nativeGetMusicCurrentPosInMS(long j, long j2);

    private static native long nativeGetMusicDurationInMS(long j, String str);

    private static native int nativeGetMusicTrackCount(long j, long j2);

    private static native void nativePausePlayMusic(long j, long j2);

    private static native void nativePreloadMusic(long j, long j2, TXAudioEffectManagerImpl$AudioBgmParams tXAudioEffectManagerImpl$AudioBgmParams);

    private static native void nativeResumePlayMusic(long j, long j2);

    private static native void nativeSeekMusicToPosInMS(long j, long j2, long j3);

    private static native void nativeSetAllMusicVolume(long j, int i);

    private static native void nativeSetMusicObserver(long j, TXAudioEffectManagerImpl$MusicPlayObserver tXAudioEffectManagerImpl$MusicPlayObserver);

    private static native void nativeSetMusicPitch(long j, long j2, float f);

    private static native void nativeSetMusicPlayoutVolume(long j, long j2, int i);

    private static native void nativeSetMusicPublishVolume(long j, long j2, int i);

    private static native void nativeSetMusicScratchSpeedRate(long j, long j2, float f);

    private static native void nativeSetMusicSpeedRate(long j, long j2, float f);

    private static native void nativeSetMusicTrack(long j, long j2, int i);

    private static native void nativeSetPreloadObserver(long j, TXAudioEffectManagerImpl$MusicPreloadObserver tXAudioEffectManagerImpl$MusicPreloadObserver);

    private static native void nativeSetVoiceCaptureVolume(long j, int i);

    private static native void nativeSetVoiceChangerType(long j, int i);

    private static native void nativeSetVoiceEarMonitorVolume(long j, int i);

    private static native void nativeSetVoicePitch(long j, double d);

    private static native void nativeSetVoiceReverbType(long j, int i);

    private static native void nativeStartPlayMusic(long j, long j2, TXAudioEffectManagerImpl$AudioBgmParams tXAudioEffectManagerImpl$AudioBgmParams);

    private static native void nativeStopPlayMusic(long j, long j2);

    public static TXAudioEffectManager$TXVoiceChangerType voiceChangerTypeFromInt(int i) {
        if (i == 0) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_0;
        }
        if (i == 1) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_1;
        }
        if (i == 2) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_2;
        }
        if (i == 3) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_3;
        }
        if (i == 4) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_4;
        }
        if (i == 5) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_5;
        }
        if (i == 6) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_6;
        }
        if (i == 7) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_7;
        }
        if (i == 8) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_8;
        }
        if (i == 9) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_9;
        }
        if (i == 10) {
            return TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_10;
        }
        return i == 11 ? TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_11 : TXAudioEffectManager$TXVoiceChangerType.TXLiveVoiceChangerType_0;
    }

    public static TXAudioEffectManager$TXVoiceReverbType voiceReverbTypeFromInt(int i) {
        if (i == 0) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_0;
        }
        if (i == 1) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_1;
        }
        if (i == 2) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_2;
        }
        if (i == 3) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_3;
        }
        if (i == 4) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_4;
        }
        if (i == 5) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_5;
        }
        if (i == 6) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_6;
        }
        if (i == 7) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_7;
        }
        if (i == 8) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_8;
        }
        if (i == 9) {
            return TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_9;
        }
        return i == 10 ? TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_10 : TXAudioEffectManager$TXVoiceReverbType.TXLiveVoiceReverbType_0;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void enableVoiceEarMonitor(boolean z) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeEnableVoiceEarMonitor(j, z);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeDestroy(j);
            this.mNativeAudioEffectMgr = 0L;
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicCurrentPosInMS(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            return nativeGetMusicCurrentPosInMS(j, i);
        }
        return 0L;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public long getMusicDurationInMS(String str) {
        if (TextUtils.isEmpty(str)) {
            LiteavLog.e(TAG, "getMusicDurationInMS invalid params");
            return 0L;
        }
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            return nativeGetMusicDurationInMS(j, str);
        }
        return 0L;
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public int getMusicTrackCount(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            return nativeGetMusicTrackCount(j, i);
        }
        return 0;
    }

    public void pauseAudioEffect(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativePausePlayMusic(j, convertToEffectId(i));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void pausePlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativePausePlayMusic(j, i);
        }
    }

    public void playAudioEffect(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam) {
        if (tXAudioEffectManager$AudioMusicParam == null || TextUtils.isEmpty(tXAudioEffectManager$AudioMusicParam.path)) {
            LiteavLog.e(TAG, "startPlayMusic invalid params");
            return;
        }
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeStartPlayMusic(j, convertToEffectId(tXAudioEffectManager$AudioMusicParam.id), new TXAudioEffectManagerImpl$AudioBgmParams(tXAudioEffectManager$AudioMusicParam));
            synchronized (this) {
                this.mEffectIdList.add(Integer.valueOf(tXAudioEffectManager$AudioMusicParam.id));
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public boolean preloadMusic(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam) {
        if (tXAudioEffectManager$AudioMusicParam == null) {
            LiteavLog.e(TAG, "preloadMusic invalid params");
            return false;
        }
        long j = this.mNativeAudioEffectMgr;
        if (j == 0) {
            return true;
        }
        nativePreloadMusic(j, tXAudioEffectManager$AudioMusicParam.id, new TXAudioEffectManagerImpl$AudioBgmParams(tXAudioEffectManager$AudioMusicParam));
        return true;
    }

    public void resumeAudioEffect(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeResumePlayMusic(j, convertToEffectId(i));
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void resumePlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeResumePlayMusic(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void seekMusicToPosInMS(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSeekMusicToPosInMS(j, i, i2);
        }
    }

    public void setAllAudioEffectsVolume(int i) {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                try {
                    Iterator<Integer> it = this.mEffectIdList.iterator();
                    while (it.hasNext()) {
                        setAudioEffectVolume(it.next().intValue(), i);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setAllMusicVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetAllMusicVolume(j, i);
        }
    }

    public void setAudioEffectVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPlayoutVolume(j, convertToEffectId(i), i2);
            nativeSetMusicPublishVolume(this.mNativeAudioEffectMgr, convertToEffectId(i), i2);
        }
    }

    public void setEffectObserver(int i, TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            TXAudioEffectManagerImpl$MusicPlayObserver tXAudioEffectManagerImpl$MusicPlayObserver = this.mMusicPlayObserver;
            if (tXAudioEffectManager$TXMusicPlayObserver != null) {
                tXAudioEffectManagerImpl$MusicPlayObserver.addObserver(convertToEffectId(i), tXAudioEffectManager$TXMusicPlayObserver);
            } else {
                tXAudioEffectManagerImpl$MusicPlayObserver.removeObserver(convertToEffectId(i));
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicObserver(int i, TXAudioEffectManager$TXMusicPlayObserver tXAudioEffectManager$TXMusicPlayObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            TXAudioEffectManagerImpl$MusicPlayObserver tXAudioEffectManagerImpl$MusicPlayObserver = this.mMusicPlayObserver;
            if (tXAudioEffectManager$TXMusicPlayObserver != null) {
                tXAudioEffectManagerImpl$MusicPlayObserver.addObserver(i, tXAudioEffectManager$TXMusicPlayObserver);
            } else {
                tXAudioEffectManagerImpl$MusicPlayObserver.removeObserver(i);
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPitch(int i, float f) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPitch(j, i, f);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPlayoutVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPlayoutVolume(j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicPublishVolume(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicPublishVolume(j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicScratchSpeedRate(int i, float f) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicScratchSpeedRate(j, i, f);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicSpeedRate(int i, float f) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicSpeedRate(j, i, f);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setMusicTrack(int i, int i2) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetMusicTrack(j, i, i2);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setPreloadObserver(TXAudioEffectManager$TXMusicPreloadObserver tXAudioEffectManager$TXMusicPreloadObserver) {
        if (this.mNativeAudioEffectMgr != 0) {
            this.mMusicPreloadObserver.setObserver(tXAudioEffectManager$TXMusicPreloadObserver);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceCaptureVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoiceCaptureVolume(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceChangerType(TXAudioEffectManager$TXVoiceChangerType tXAudioEffectManager$TXVoiceChangerType) {
        long j = this.mNativeAudioEffectMgr;
        if (j == 0 || tXAudioEffectManager$TXVoiceChangerType == null) {
            return;
        }
        nativeSetVoiceChangerType(j, tXAudioEffectManager$TXVoiceChangerType.getNativeValue());
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceEarMonitorVolume(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoiceEarMonitorVolume(j, i);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoicePitch(double d) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeSetVoicePitch(j, d);
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void setVoiceReverbType(TXAudioEffectManager$TXVoiceReverbType tXAudioEffectManager$TXVoiceReverbType) {
        long j = this.mNativeAudioEffectMgr;
        if (j == 0 || tXAudioEffectManager$TXVoiceReverbType == null) {
            return;
        }
        nativeSetVoiceReverbType(j, tXAudioEffectManager$TXVoiceReverbType.getNativeValue());
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public boolean startPlayMusic(TXAudioEffectManager$AudioMusicParam tXAudioEffectManager$AudioMusicParam) {
        if (tXAudioEffectManager$AudioMusicParam == null) {
            LiteavLog.e(TAG, "startPlayMusic invalid params");
            return false;
        }
        long j = this.mNativeAudioEffectMgr;
        if (j == 0) {
            return true;
        }
        nativeStartPlayMusic(j, tXAudioEffectManager$AudioMusicParam.id, new TXAudioEffectManagerImpl$AudioBgmParams(tXAudioEffectManager$AudioMusicParam));
        return true;
    }

    public void stopAllAudioEffects() {
        if (this.mNativeAudioEffectMgr != 0) {
            synchronized (this) {
                try {
                    for (Integer num : this.mEffectIdList) {
                        this.mMusicPlayObserver.removeObserver(convertToEffectId(num.intValue()));
                        nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(num.intValue()));
                    }
                    this.mEffectIdList.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void stopAudioEffect(int i) {
        if (this.mNativeAudioEffectMgr != 0) {
            this.mMusicPlayObserver.removeObserver(convertToEffectId(i));
            nativeStopPlayMusic(this.mNativeAudioEffectMgr, convertToEffectId(i));
            synchronized (this) {
                try {
                    int iIndexOf = this.mEffectIdList.indexOf(Integer.valueOf(i));
                    if (iIndexOf >= 0) {
                        this.mEffectIdList.remove(iIndexOf);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // com.tencent.liteav.audio.TXAudioEffectManager
    public void stopPlayMusic(int i) {
        long j = this.mNativeAudioEffectMgr;
        if (j != 0) {
            nativeStopPlayMusic(j, i);
        }
    }
}
