package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class OfflineRecognizer {
    public static final OfflineRecognizer$Companion Companion = new OfflineRecognizer$Companion(null);
    private final OfflineRecognizerConfig config;
    private long ptr;

    static {
        System.loadLibrary("sherpa-onnx-jni");
    }

    public OfflineRecognizer(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig) {
        offlineRecognizerConfig.getClass();
        this.config = offlineRecognizerConfig;
        this.ptr = assetManager != null ? newFromAsset(assetManager, offlineRecognizerConfig) : newFromFile(offlineRecognizerConfig);
    }

    private final native long createStream(long j);

    private final native long createStreamWithHotwords(long j, String str);

    private final native void decode(long j, long j2);

    private final native void delete(long j);

    private final native OfflineRecognizerResult getResult(long j);

    private final native long newFromAsset(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig);

    private final native long newFromFile(OfflineRecognizerConfig offlineRecognizerConfig);

    public static final native void prependAdspLibraryPath(String str);

    private final native void setConfig(long j, OfflineRecognizerConfig offlineRecognizerConfig);

    public final OfflineStream createStream(String str) {
        str.getClass();
        return new OfflineStream(createStreamWithHotwords(this.ptr, str));
    }

    public final void decode(OfflineStream offlineStream) {
        offlineStream.getClass();
        decode(this.ptr, offlineStream.getPtr());
    }

    public final void finalize() {
        long j = this.ptr;
        if (j != 0) {
            delete(j);
            this.ptr = 0L;
        }
    }

    public final OfflineRecognizerConfig getConfig() {
        return this.config;
    }

    public final OfflineRecognizerResult getResult(OfflineStream offlineStream) {
        offlineStream.getClass();
        return getResult(offlineStream.getPtr());
    }

    public final void release() {
        finalize();
    }

    public final void setConfig(OfflineRecognizerConfig offlineRecognizerConfig) {
        offlineRecognizerConfig.getClass();
        setConfig(this.ptr, offlineRecognizerConfig);
    }

    public final OfflineStream createStream() {
        return new OfflineStream(createStream(this.ptr));
    }

    public /* synthetic */ OfflineRecognizer(AssetManager assetManager, OfflineRecognizerConfig offlineRecognizerConfig, int i, ts0 ts0Var) {
        this((i & 1) != 0 ? null : assetManager, offlineRecognizerConfig);
    }
}
