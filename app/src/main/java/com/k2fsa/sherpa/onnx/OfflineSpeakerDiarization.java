package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineSpeakerDiarization {
    public static final OfflineSpeakerDiarization$Companion Companion = new OfflineSpeakerDiarization$Companion(null);
    private final OfflineSpeakerDiarizationConfig config;
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OfflineSpeakerDiarization(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig) {
        offlineSpeakerDiarizationConfig.getClass();
        this.config = offlineSpeakerDiarizationConfig;
        this.ptr = assetManager != null ? newFromAsset(assetManager, offlineSpeakerDiarizationConfig) : newFromFile(offlineSpeakerDiarizationConfig);
    }

    private final native void delete(long j);

    private final native int getSampleRate(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    private final native long newFromFile(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    private final native OfflineSpeakerDiarizationSegment[] process(long j, float[] fArr);

    private final native OfflineSpeakerDiarizationSegment[] processWithCallback(long j, float[] fArr, Function3 function3, long j2);

    public static /* synthetic */ OfflineSpeakerDiarizationSegment[] processWithCallback$default(OfflineSpeakerDiarization offlineSpeakerDiarization, float[] fArr, Function3 function3, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = 0;
        }
        return offlineSpeakerDiarization.processWithCallback(fArr, function3, j);
    }

    private final native void setConfig(long j, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig);

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OfflineSpeakerDiarizationConfig getConfig() {
        return this.config;
    }

    public final OfflineSpeakerDiarizationSegment[] process(float[] fArr) {
        fArr.getClass();
        return process(this.ptr, fArr);
    }

    public final OfflineSpeakerDiarizationSegment[] processWithCallback(float[] fArr, Function3 function3, long j) {
        fArr.getClass();
        function3.getClass();
        return processWithCallback(this.ptr, fArr, function3, j);
    }

    public final void release() {
        finalize();
    }

    public final int sampleRate() {
        return getSampleRate(this.ptr);
    }

    public final void setConfig(OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig) {
        offlineSpeakerDiarizationConfig.getClass();
        setConfig(this.ptr, offlineSpeakerDiarizationConfig);
    }

    public /* synthetic */ OfflineSpeakerDiarization(AssetManager assetManager, OfflineSpeakerDiarizationConfig offlineSpeakerDiarizationConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, offlineSpeakerDiarizationConfig);
    }
}
