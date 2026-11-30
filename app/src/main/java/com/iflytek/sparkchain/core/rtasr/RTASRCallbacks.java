package com.iflytek.sparkchain.core.rtasr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface RTASRCallbacks {
    default void onBeginOfSpeech() {
        System.out.println("检测到说话开始");
    }

    default void onEndOfSpeech() {
        System.out.println("检测到说话结束");
    }

    void onError(RTASR$RtAsrError rTASR$RtAsrError, Object obj);

    void onResult(RTASR$RtAsrResult rTASR$RtAsrResult, Object obj);
}
