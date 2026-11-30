package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlinePunctuation {
    public static final OnlinePunctuation$Companion Companion = new OnlinePunctuation$Companion(null);
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OnlinePunctuation(AssetManager assetManager, OnlinePunctuationConfig onlinePunctuationConfig) {
        onlinePunctuationConfig.getClass();
        this.ptr = assetManager != null ? newFromAsset(assetManager, onlinePunctuationConfig) : newFromFile(onlinePunctuationConfig);
    }

    private final native String addPunctuation(long j, String str);

    private final native void delete(long j);

    private final native long newFromAsset(AssetManager assetManager, OnlinePunctuationConfig onlinePunctuationConfig);

    private final native long newFromFile(OnlinePunctuationConfig onlinePunctuationConfig);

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

    public /* synthetic */ OnlinePunctuation(AssetManager assetManager, OnlinePunctuationConfig onlinePunctuationConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, onlinePunctuationConfig);
    }
}
