package com.iflytek.sparkchain.core.media.record;

import com.iflytek.sparkchain.core.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface PcmRecorder$PcmRecordListener {
    void onDecibel(int i);

    void onError(SpeechError speechError);

    void onRecordBuffer(byte[] bArr, int i, int i2);

    void onRecordReleased();

    void onRecordStarted(boolean z);
}
