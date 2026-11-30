package com.iflytek.sparkchain.media.record;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PcmRecorder$1 implements PcmRecorder$startFinishListener {
    boolean isInit = false;
    final /* synthetic */ PcmRecorder this$0;

    public PcmRecorder$1(PcmRecorder pcmRecorder) {
        this.this$0 = pcmRecorder;
    }

    @Override // com.iflytek.sparkchain.media.record.PcmRecorder$startFinishListener
    public void onFinish() {
        if (this.isInit) {
            return;
        }
        this.this$0.startRecording();
        this.isInit = true;
    }
}
