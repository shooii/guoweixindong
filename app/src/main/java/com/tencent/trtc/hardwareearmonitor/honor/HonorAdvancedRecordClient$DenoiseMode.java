package com.tencent.trtc.hardwareearmonitor.honor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HonorAdvancedRecordClient$DenoiseMode {
    DENOISE_NN_MODE(1);

    private final int mDenoiseMode;

    HonorAdvancedRecordClient$DenoiseMode(int i) {
        this.mDenoiseMode = i;
    }

    public final int getMode() {
        return this.mDenoiseMode;
    }
}
