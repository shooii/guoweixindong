package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface LLMCallbacks {
    void onLLMError(LLMError lLMError, Object obj);

    void onLLMEvent(LLMEvent lLMEvent, Object obj);

    void onLLMResult(LLMResult lLMResult, Object obj);
}
