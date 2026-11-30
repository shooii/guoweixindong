package com.iflytek.sparkchain.core.raasr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface RAASRCallbacks {
    void onError(RAASR$RaAsrError rAASR$RaAsrError, Object obj);

    void onProcess(double d, double d2, double d3, double d4, Object obj);

    void onResult(RAASR$RaAsrResult rAASR$RaAsrResult, Object obj);
}
