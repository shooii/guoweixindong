package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflinePunctuation {
    public static final OfflinePunctuation$Companion Companion = new OfflinePunctuation$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OfflinePunctuation(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig) {
        offlinePunctuationConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, offlinePunctuationConfig) : newFromFile(offlinePunctuationConfig);
    }

    private final native String addPunctuation(long j, String str);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig);

    private final native long newFromFile(OfflinePunctuationConfig offlinePunctuationConfig);

    public final String addPunctuation(String str) {
        str.getClass();
        return addPunctuation(this.ptr, str);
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

    public /* synthetic */ OfflinePunctuation(AssetManager assetManager, OfflinePunctuationConfig offlinePunctuationConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, offlinePunctuationConfig);
    }
}
