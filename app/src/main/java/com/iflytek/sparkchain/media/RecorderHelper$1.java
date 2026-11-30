package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener;
import com.iflytek.sparkchain.media.record.b;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RecorderHelper$1 implements b {
    final /* synthetic */ PcmRecorder$PcmRecordListener val$listener;

    public RecorderHelper$1(PcmRecorder$PcmRecordListener pcmRecorder$PcmRecordListener) {
        this.val$listener = pcmRecorder$PcmRecordListener;
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onBuffer(byte[] bArr, int i, int i2) {
        this.val$listener.onRecordBuffer(bArr, i, i2);
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onDecibel(int i) {
        this.val$listener.onDecibel(i);
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onError(SpeechError speechError) {
        this.val$listener.onError((com.iflytek.sparkchain.core.media.speech.SpeechError) speechError);
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onRelease() {
        this.val$listener.onRecordReleased();
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onStart(boolean z) {
        this.val$listener.onRecordStarted(z);
    }
}
