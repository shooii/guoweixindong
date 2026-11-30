package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class AudioTagging {
    public static final AudioTagging$Companion Companion = new AudioTagging$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public AudioTagging(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig) {
        audioTaggingConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, audioTaggingConfig) : newFromFile(audioTaggingConfig);
    }

    private final native AudioEvent[] compute(long j, long j2, int i);

    public static /* synthetic */ AudioEvent[] compute$default(AudioTagging audioTagging, OfflineStream offlineStream, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = -1;
        }
        return audioTagging.compute(offlineStream, i);
    }

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig);

    private final native long newFromFile(AudioTaggingConfig audioTaggingConfig);

    public final AudioEvent[] compute(OfflineStream offlineStream, int i) {
        offlineStream.getClass();
        return compute(this.ptr, offlineStream.getPtr(), i);
    }

    public final OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final void release() {
        finalize();
    }

    public /* synthetic */ AudioTagging(AssetManager assetManager, AudioTaggingConfig audioTaggingConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, audioTaggingConfig);
    }
}
