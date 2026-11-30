package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpeakerEmbeddingExtractor {
    public static final SpeakerEmbeddingExtractor$Companion Companion = new SpeakerEmbeddingExtractor$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public SpeakerEmbeddingExtractor(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig) {
        speakerEmbeddingExtractorConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, speakerEmbeddingExtractorConfig) : newFromFile(speakerEmbeddingExtractorConfig);
    }

    private final native float[] compute(long j, long j2);

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native int dim(long j);

    private final native boolean isReady(long j, long j2);

    private final native long newFromAsset(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig);

    private final native long newFromFile(SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig);

    public final float[] compute(OnlineStream onlineStream) {
        onlineStream.getClass();
        return compute(this.ptr, onlineStream.getPtr());
    }

    public final OnlineStream createStream() {
        return new OnlineStream(createStream(this.ptr));
    }

    public final int dim() {
        return dim(this.ptr);
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final boolean isReady(OnlineStream onlineStream) {
        onlineStream.getClass();
        return isReady(this.ptr, onlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public /* synthetic */ SpeakerEmbeddingExtractor(AssetManager assetManager, SpeakerEmbeddingExtractorConfig speakerEmbeddingExtractorConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, speakerEmbeddingExtractorConfig);
    }
}
