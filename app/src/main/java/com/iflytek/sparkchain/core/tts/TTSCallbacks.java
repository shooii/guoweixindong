package com.iflytek.sparkchain.core.tts;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface TTSCallbacks {
    void onError(TTS$TTSError tTS$TTSError, Object obj);

    default void onEvent(TTS$TTSEvent tTS$TTSEvent, Object obj) {
        Log.v("TTSCallbacks", "default   onEvent:" + tTS$TTSEvent.getPhoneme() + "," + tTS$TTSEvent.getType());
    }

    void onResult(TTS$TTSResult tTS$TTSResult, Object obj);
}
