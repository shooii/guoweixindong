package com.iflytek.sparkchain.core.asr;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AsrCallbacks {
    default void onBeginOfSpeech() {
        System.out.println("检测到说话开始");
    }

    default void onEndOfSpeech() {
        System.out.println("检测到说话结束");
    }

    void onError(ASR$ASRError aSR$ASRError, Object obj);

    default void onRecordVolume(double d, int i) {
        System.out.println("检测到说话分贝");
    }

    void onResult(ASR$ASRResult aSR$ASRResult, Object obj);
}
