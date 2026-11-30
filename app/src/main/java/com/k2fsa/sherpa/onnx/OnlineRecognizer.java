package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OnlineRecognizer {
    public static final OnlineRecognizer$Companion Companion = new OnlineRecognizer$Companion(null);
    private final OnlineRecognizerConfig config;
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OnlineRecognizer(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig) {
        onlineRecognizerConfig.getClass();
        this.config = onlineRecognizerConfig;
        this.ptr = assetManager != null ? newFromAsset(assetManager, onlineRecognizerConfig) : newFromFile(onlineRecognizerConfig);
    }

    private final native long createStream(long j, String str);

    public static /* synthetic */ OnlineStream createStream$default(OnlineRecognizer onlineRecognizer, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return onlineRecognizer.createStream(str);
    }

    private final native void decode(long j, long j2);

    private final native void delete(long j);

    private final native OnlineRecognizerResult getResult(long j, long j2);

    private final native boolean isEndpoint(long j, long j2);

    private final native boolean isReady(long j, long j2);

    private final native long newFromAsset(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig);

    private final native long newFromFile(OnlineRecognizerConfig onlineRecognizerConfig);

    public static final native void prependAdspLibraryPath(String str);

    private final native void reset(long j, long j2);

    public final OnlineStream createStream(String str) {
        str.getClass();
        return new OnlineStream(createStream(this.ptr, str));
    }

    public final void decode(OnlineStream onlineStream) {
        onlineStream.getClass();
        decode(this.ptr, onlineStream.getPtr());
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OnlineRecognizerConfig getConfig() {
        return this.config;
    }

    public final OnlineRecognizerResult getResult(OnlineStream onlineStream) {
        onlineStream.getClass();
        return getResult(this.ptr, onlineStream.getPtr());
    }

    public final boolean isEndpoint(OnlineStream onlineStream) {
        onlineStream.getClass();
        return isEndpoint(this.ptr, onlineStream.getPtr());
    }

    public final boolean isReady(OnlineStream onlineStream) {
        onlineStream.getClass();
        return isReady(this.ptr, onlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public final void reset(OnlineStream onlineStream) {
        onlineStream.getClass();
        reset(this.ptr, onlineStream.getPtr());
    }

    public /* synthetic */ OnlineRecognizer(AssetManager assetManager, OnlineRecognizerConfig onlineRecognizerConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, onlineRecognizerConfig);
    }
}
