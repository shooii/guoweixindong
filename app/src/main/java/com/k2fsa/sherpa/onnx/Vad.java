package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import defpackage.ts0;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Vad {
    public static final Vad$Companion Companion = new Vad$Companion(null);
    private VadModelConfig config;
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public Vad(AssetManager assetManager, VadModelConfig vadModelConfig) {
        vadModelConfig.getClass();
        this.config = vadModelConfig;
        if (assetManager != null) {
            this.ptr = newFromAsset(assetManager, vadModelConfig);
        } else {
            this.ptr = newFromFile(vadModelConfig);
        }
    }

    private final native void acceptWaveform(long j, float[] fArr);

    private final native void clear(long j);

    private final native float compute(long j, float[] fArr);

    private final native void delete(long j);

    private final native boolean empty(long j);

    private final native void flush(long j);

    private final native SpeechSegment front(long j);

    private final native boolean isSpeechDetected(long j);

    private final native long newFromAsset(AssetManager assetManager, VadModelConfig vadModelConfig);

    private final native long newFromFile(VadModelConfig vadModelConfig);

    private final native void pop(long j);

    private final native void reset(long j);

    public final void acceptWaveform(float[] fArr) {
        fArr.getClass();
        acceptWaveform(this.ptr, fArr);
    }

    public final void clear() {
        clear(this.ptr);
    }

    public final float compute(float[] fArr) {
        fArr.getClass();
        return compute(this.ptr, fArr);
    }

    public final boolean empty() {
        return empty(this.ptr);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void flush() {
        flush(this.ptr);
    }

    public final SpeechSegment front() {
        return front(this.ptr);
    }

    public final VadModelConfig getConfig() {
        return this.config;
    }

    public final boolean isSpeechDetected() {
        return isSpeechDetected(this.ptr);
    }

    public final void pop() {
        pop(this.ptr);
    }

    public final void release() {
        finalize();
    }

    public final void reset() {
        reset(this.ptr);
    }

    public final void setConfig(VadModelConfig vadModelConfig) {
        vadModelConfig.getClass();
        this.config = vadModelConfig;
    }

    public /* synthetic */ Vad(AssetManager assetManager, VadModelConfig vadModelConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, vadModelConfig);
    }
}
