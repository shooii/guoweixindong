package com.k2fsa.sherpa.onnx;

import android.content.res.AssetManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class WaveReader$Companion {
    public /* synthetic */ WaveReader$Companion(ts0 ts0Var) {
        this();
    }

    public final WaveData readWave(AssetManager assetManager, String str) {
        assetManager.getClass();
        str.getClass();
        return readWaveFromAsset(assetManager, str);
    }

    public final native WaveData readWaveFromAsset(AssetManager assetManager, String str);

    public final native WaveData readWaveFromFile(String str);

    private WaveReader$Companion() {
    }

    public final WaveData readWave(String str) {
        str.getClass();
        return readWaveFromFile(str);
    }
}
