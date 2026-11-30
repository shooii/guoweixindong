package com.tencent.liteav.trtc;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.trtc.TRTCCloudDef$TRTCAudioFrame;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::trtc")
public class AudioVodTrackJni {
    private long mNativeAudioVodTrackJni;

    public AudioVodTrackJni() {
        this.mNativeAudioVodTrackJni = 0L;
        this.mNativeAudioVodTrackJni = nativeCreateAudioVodTrackJni(this);
    }

    private static native void nativeClean(long j);

    private static native long nativeCreateAudioVodTrackJni(AudioVodTrackJni audioVodTrackJni);

    private static native void nativeEnablePlayout(long j, boolean z);

    private static native void nativePause(long j);

    private static native void nativeResume(long j);

    private static native void nativeSeek(long j);

    private static native void nativeSetPlayoutVolume(long j, int i);

    private static native int nativeWriteData(long j, AudioVodTrackJni$AudioFrame audioVodTrackJni$AudioFrame);

    public synchronized void clean() {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativeClean(j);
        }
    }

    public synchronized void enablePlayout(boolean z) {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativeEnablePlayout(j, z);
        }
    }

    public synchronized void pause() {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativePause(j);
        }
    }

    public synchronized void resume() {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativeResume(j);
        }
    }

    public synchronized void seek() {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativeSeek(j);
        }
    }

    public synchronized void setPlayoutVolume(int i) {
        long j = this.mNativeAudioVodTrackJni;
        if (j != 0) {
            nativeSetPlayoutVolume(j, i);
        }
    }

    public synchronized int writeData(TRTCCloudDef$TRTCAudioFrame tRTCCloudDef$TRTCAudioFrame) {
        long j = this.mNativeAudioVodTrackJni;
        if (j == 0) {
            return -1;
        }
        return nativeWriteData(j, new AudioVodTrackJni$AudioFrame(tRTCCloudDef$TRTCAudioFrame));
    }
}
