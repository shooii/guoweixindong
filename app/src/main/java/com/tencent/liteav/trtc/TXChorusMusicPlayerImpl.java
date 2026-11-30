package com.tencent.liteav.trtc;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.trtc.TRTCCloud;
import com.tencent.trtc.TRTCCloudDef$TRTCParams;
import com.tencent.trtc.TXChorusMusicPlayer;
import com.tencent.trtc.TXChorusMusicPlayer$ITXChorusPlayerListener;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusCopyrightedMusicParams;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusError;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusExternalMusicParams;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusMusicTrack;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusRole;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusStopReason;
import com.tencent.trtc.TXChorusMusicPlayer$TXChorusYsdMusicParams;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::chorus")
public class TXChorusMusicPlayerImpl extends TXChorusMusicPlayer {
    private static final String TAG = "TXChorusMusicPlayerImpl";
    private final TXChorusMusicPlayerImpl$ChorusPlayerListener mListener = new TXChorusMusicPlayerImpl$ChorusPlayerListener((byte) 0);
    private long mNativePtr;
    private TRTCCloud mSubTRTCCloud;
    private TRTCCloud mTRTCCloud;

    private TXChorusMusicPlayerImpl(TRTCCloud tRTCCloud, String str, TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener) {
        long nativePointer;
        long nativePointer2 = 0;
        this.mNativePtr = 0L;
        this.mTRTCCloud = null;
        this.mSubTRTCCloud = null;
        if (tRTCCloud == null) {
            return;
        }
        this.mTRTCCloud = tRTCCloud;
        try {
            nativePointer = parseNativePointer(tRTCCloud.callExperimentalAPI("{\"api\":\"getNativeHandle\"}"));
        } catch (Throwable th) {
            LiteavLog.e(TAG, "get main trtcCloud native handle fail.", th);
            nativePointer = 0;
        }
        try {
            TRTCCloud tRTCCloudCreateSubCloud = tRTCCloud.createSubCloud();
            this.mSubTRTCCloud = tRTCCloudCreateSubCloud;
            nativePointer2 = parseNativePointer(tRTCCloudCreateSubCloud.callExperimentalAPI("{\"api\":\"getNativeHandle\"}"));
        } catch (Throwable th2) {
            LiteavLog.e(TAG, "get sub trtcCloud native handle fail.", th2);
        }
        long j = nativePointer2;
        TXChorusMusicPlayerImpl$ChorusPlayerListener tXChorusMusicPlayerImpl$ChorusPlayerListener = this.mListener;
        tXChorusMusicPlayerImpl$ChorusPlayerListener.a = tXChorusMusicPlayer$ITXChorusPlayerListener;
        this.mNativePtr = nativeCreate(nativePointer, j, str, tXChorusMusicPlayerImpl$ChorusPlayerListener);
    }

    public static /* synthetic */ TXChorusMusicPlayer$TXChorusError access$100(int i) {
        return convertIntValueToTXChorusError(i);
    }

    public static /* synthetic */ TXChorusMusicPlayer$TXChorusStopReason access$200(int i) {
        return convertIntValueToTXChorusStopReason(i);
    }

    private static TXChorusMusicPlayer$TXChorusError convertIntValueToTXChorusError(int i) {
        switch (i) {
            case 1:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorInvalidParameters;
            case 2:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorTrtcCloudNotFound;
            case 3:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorRestrictedToLeadSinger;
            case 4:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorMusicPreloadRequired;
            case 5:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorMusicLoadFailed;
            case 6:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorMusicDecodeFailed;
            case 7:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorEnterRoomFailed;
            case 8:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorRoomDisconnected;
            case 9:
                return TXChorusMusicPlayer$TXChorusError.TXChorusErrorTrtcError;
            default:
                LiteavLog.w(TAG, "chorus error value is undefined. chorusErrorValue=".concat(String.valueOf(i)));
                return null;
        }
    }

    private static TXChorusMusicPlayer$TXChorusStopReason convertIntValueToTXChorusStopReason(int i) {
        if (i == 1) {
            return TXChorusMusicPlayer$TXChorusStopReason.TXChorusStopReasonStopped;
        }
        if (i == 2) {
            return TXChorusMusicPlayer$TXChorusStopReason.TXChorusStopReasonCompleted;
        }
        if (i == 3) {
            return TXChorusMusicPlayer$TXChorusStopReason.TXChorusStopReasonError;
        }
        if (i == 4) {
            return TXChorusMusicPlayer$TXChorusStopReason.TXChorusStopReasonLeaderSingerDisconnected;
        }
        LiteavLog.w(TAG, "chorus stop reason value is undefined. stopReasonValue=".concat(String.valueOf(i)));
        return TXChorusMusicPlayer$TXChorusStopReason.TXChorusStopReasonStopped;
    }

    public static TXChorusMusicPlayer create(TRTCCloud tRTCCloud, String str, TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener) {
        return new TXChorusMusicPlayerImpl(tRTCCloud, str, tXChorusMusicPlayer$ITXChorusPlayerListener);
    }

    private static int getTXChorusMusicTrackIntValue(TXChorusMusicPlayer$TXChorusMusicTrack tXChorusMusicPlayer$TXChorusMusicTrack) {
        if (tXChorusMusicPlayer$TXChorusMusicTrack == null) {
            LiteavLog.w(TAG, "music track enum is null. musicTrack=".concat(String.valueOf(tXChorusMusicPlayer$TXChorusMusicTrack)));
            return -1;
        }
        int i = TXChorusMusicPlayerImpl$1.b[tXChorusMusicPlayer$TXChorusMusicTrack.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                LiteavLog.w(TAG, "music track enum is unknown. musicTrack=".concat(String.valueOf(tXChorusMusicPlayer$TXChorusMusicTrack)));
                return -1;
            }
        }
        return i2;
    }

    private static int getTXChorusRoleIntValue(TXChorusMusicPlayer$TXChorusRole tXChorusMusicPlayer$TXChorusRole) {
        if (tXChorusMusicPlayer$TXChorusRole == null) {
            LiteavLog.w(TAG, "chorus role enum is null. chorusRole=".concat(String.valueOf(tXChorusMusicPlayer$TXChorusRole)));
            return -1;
        }
        int i = TXChorusMusicPlayerImpl$1.a[tXChorusMusicPlayer$TXChorusRole.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        LiteavLog.w(TAG, "chorus role enum is unknown. chorusRole=".concat(String.valueOf(tXChorusMusicPlayer$TXChorusRole)));
                        return -1;
                    }
                }
            }
        }
        return i2;
    }

    private static native void nativeCallExperimentalAPI(long j, String str);

    private static native long nativeCreate(long j, long j2, String str, TXChorusMusicPlayerImpl$ChorusPlayerListener tXChorusMusicPlayerImpl$ChorusPlayerListener);

    private static native void nativeDestroy(long j);

    private static native void nativeLoadExternalMusic(long j, String str, String str2, String str3, boolean z, int i);

    private static native void nativeLoadMusic(long j, String str, String str2, String str3, String str4);

    private static native void nativeLoadYsdMusic(long j, String str, String str2, String str3, String str4, String str5, String str6, boolean z);

    private static native void nativePause(long j);

    private static native void nativeResume(long j);

    private static native void nativeSeek(long j, long j2);

    private static native void nativeSetChorusRole(long j, int i, TXChorusMusicPlayerImpl$EnterRoomParams tXChorusMusicPlayerImpl$EnterRoomParams);

    private static native void nativeSetMusicPitch(long j, float f);

    private static native void nativeSetPlayoutVolume(long j, int i);

    private static native void nativeSetPublishVolume(long j, int i);

    private static native void nativeStart(long j);

    private static native void nativeStop(long j);

    private static native void nativeSwitchMusicTrack(long j, int i);

    private static long parseNativePointer(String str) {
        try {
            BigInteger bigInteger = new BigInteger(str);
            if (bigInteger.bitLength() <= 64) {
                return bigInteger.longValue();
            }
            LiteavLog.e(TAG, "Parsing pointer exceeding 64 bits. native pointer is ".concat(String.valueOf(str)));
            return 0L;
        } catch (Throwable th) {
            LiteavLog.e(TAG, "Parsing pointer fail. native pointer is ".concat(String.valueOf(str)), th);
            return 0L;
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void callExperimentalAPI(String str) {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeCallExperimentalAPI(j, str);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void destroy() {
        TRTCCloud tRTCCloud;
        try {
            long j = this.mNativePtr;
            if (j != 0) {
                nativeDestroy(j);
                this.mNativePtr = 0L;
            }
            TRTCCloud tRTCCloud2 = this.mTRTCCloud;
            if (tRTCCloud2 != null && (tRTCCloud = this.mSubTRTCCloud) != null) {
                tRTCCloud2.destroySubCloud(tRTCCloud);
                this.mSubTRTCCloud = null;
                this.mTRTCCloud = null;
            }
            this.mListener.a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        long j = this.mNativePtr;
        if (j != 0) {
            LiteavLog.w(TAG, "object is not destroyed. will be memory leak. native pointer is %#x.", Long.valueOf(j));
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void loadExternalMusic(TXChorusMusicPlayer$TXChorusExternalMusicParams tXChorusMusicPlayer$TXChorusExternalMusicParams) {
        long j = this.mNativePtr;
        if (j != 0 && tXChorusMusicPlayer$TXChorusExternalMusicParams != null) {
            nativeLoadExternalMusic(j, tXChorusMusicPlayer$TXChorusExternalMusicParams.musicId, tXChorusMusicPlayer$TXChorusExternalMusicParams.musicUrl, tXChorusMusicPlayer$TXChorusExternalMusicParams.accompanyUrl, tXChorusMusicPlayer$TXChorusExternalMusicParams.isEncrypted, tXChorusMusicPlayer$TXChorusExternalMusicParams.encryptBlockLength);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void loadMusic(TXChorusMusicPlayer$TXChorusCopyrightedMusicParams tXChorusMusicPlayer$TXChorusCopyrightedMusicParams) {
        long j = this.mNativePtr;
        if (j != 0 && tXChorusMusicPlayer$TXChorusCopyrightedMusicParams != null) {
            nativeLoadMusic(j, tXChorusMusicPlayer$TXChorusCopyrightedMusicParams.musicId, tXChorusMusicPlayer$TXChorusCopyrightedMusicParams.playToken, tXChorusMusicPlayer$TXChorusCopyrightedMusicParams.copyrightedLicenseKey, tXChorusMusicPlayer$TXChorusCopyrightedMusicParams.copyrightedLicenseUrl);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void loadYsdMusic(TXChorusMusicPlayer$TXChorusYsdMusicParams tXChorusMusicPlayer$TXChorusYsdMusicParams) {
        long j = this.mNativePtr;
        if (j != 0 && tXChorusMusicPlayer$TXChorusYsdMusicParams != null) {
            nativeLoadYsdMusic(j, tXChorusMusicPlayer$TXChorusYsdMusicParams.musicId, tXChorusMusicPlayer$TXChorusYsdMusicParams.userId, tXChorusMusicPlayer$TXChorusYsdMusicParams.userToken, tXChorusMusicPlayer$TXChorusYsdMusicParams.deviceId, tXChorusMusicPlayer$TXChorusYsdMusicParams.appId, tXChorusMusicPlayer$TXChorusYsdMusicParams.appKey, tXChorusMusicPlayer$TXChorusYsdMusicParams.isChargedOnce);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void pause() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativePause(j);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void resume() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeResume(j);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void seek(long j) {
        long j2 = this.mNativePtr;
        if (j2 != 0) {
            nativeSeek(j2, j);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setChorusRole(TXChorusMusicPlayer$TXChorusRole tXChorusMusicPlayer$TXChorusRole, TRTCCloudDef$TRTCParams tRTCCloudDef$TRTCParams) {
        try {
            if (this.mNativePtr != 0 && tXChorusMusicPlayer$TXChorusRole != null) {
                nativeSetChorusRole(this.mNativePtr, getTXChorusRoleIntValue(tXChorusMusicPlayer$TXChorusRole), tRTCCloudDef$TRTCParams != null ? new TXChorusMusicPlayerImpl$EnterRoomParams(tRTCCloudDef$TRTCParams) : null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public void setListener(TXChorusMusicPlayer$ITXChorusPlayerListener tXChorusMusicPlayer$ITXChorusPlayerListener) {
        this.mListener.a = tXChorusMusicPlayer$ITXChorusPlayerListener;
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setMusicPitch(float f) {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeSetMusicPitch(j, f);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setPlayoutVolume(int i) {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeSetPlayoutVolume(j, i);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void setPublishVolume(int i) {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeSetPublishVolume(j, i);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void start() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeStart(j);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void stop() {
        long j = this.mNativePtr;
        if (j != 0) {
            nativeStop(j);
        }
    }

    @Override // com.tencent.trtc.TXChorusMusicPlayer
    public synchronized void switchMusicTrack(TXChorusMusicPlayer$TXChorusMusicTrack tXChorusMusicPlayer$TXChorusMusicTrack) {
        long j = this.mNativePtr;
        if (j != 0 && tXChorusMusicPlayer$TXChorusMusicTrack != null) {
            nativeSwitchMusicTrack(j, getTXChorusMusicTrackIntValue(tXChorusMusicPlayer$TXChorusMusicTrack));
        }
    }
}
