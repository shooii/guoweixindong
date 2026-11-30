package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class SpokenLanguageIdentification {
    public static final SpokenLanguageIdentification$Companion Companion = new SpokenLanguageIdentification$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public SpokenLanguageIdentification(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig) {
        spokenLanguageIdentificationConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, spokenLanguageIdentificationConfig) : newFromFile(spokenLanguageIdentificationConfig);
    }

    private final native String compute(long j, long j2);

    private final native long createStream(long j);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig);

    private final native long newFromFile(SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig);

    public final String compute(OfflineStream offlineStream) {
        offlineStream.getClass();
        return compute(this.ptr, offlineStream.getPtr());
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

    public /* synthetic */ SpokenLanguageIdentification(AssetManager assetManager, SpokenLanguageIdentificationConfig spokenLanguageIdentificationConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, spokenLanguageIdentificationConfig);
    }
}
