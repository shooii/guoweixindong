package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineSpeechDenoiser {
    public static final OnlineSpeechDenoiser$Companion Companion = new OnlineSpeechDenoiser$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OnlineSpeechDenoiser(AssetManager assetManager, OnlineSpeechDenoiserConfig onlineSpeechDenoiserConfig) {
        onlineSpeechDenoiserConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, onlineSpeechDenoiserConfig) : newFromFile(onlineSpeechDenoiserConfig);
    }

    private final native void delete(long j);

    private final native DenoisedAudio flush(long j);

    private final native int getFrameShiftInSamples(long j);

    private final native int getSampleRate(long j);

    private final native long newFromAsset(AssetManager assetManager, OnlineSpeechDenoiserConfig onlineSpeechDenoiserConfig);

    private final native long newFromFile(OnlineSpeechDenoiserConfig onlineSpeechDenoiserConfig);

    private final native void reset(long j);

    private final native DenoisedAudio run(long j, float[] fArr, int i);

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final DenoisedAudio flush() {
        return flush(this.ptr);
    }

    public final int getFrameShiftInSamples() {
        return getFrameShiftInSamples(this.ptr);
    }

    public final int getSampleRate() {
        return getSampleRate(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final void reset() {
        reset(this.ptr);
    }

    public final DenoisedAudio run(float[] fArr, int i) {
        fArr.getClass();
        return run(this.ptr, fArr, i);
    }

    public /* synthetic */ OnlineSpeechDenoiser(AssetManager assetManager, OnlineSpeechDenoiserConfig onlineSpeechDenoiserConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, onlineSpeechDenoiserConfig);
    }
}
