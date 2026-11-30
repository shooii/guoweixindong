package com.iflytek.sparkchain.media.record;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.constants.ErrorCode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class PcmRecorder$3 extends Handler {
    final /* synthetic */ PcmRecorder this$0;

    public PcmRecorder$3(PcmRecorder pcmRecorder) {
        this.this$0 = pcmRecorder;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        try {
            int i = message.what;
            if (i == 0) {
                PcmRecorder.access$500(this.this$0).set(false);
                if (PcmRecorder.access$600(this.this$0) == null) {
                    PcmRecorder.access$700(this.this$0);
                    PcmRecorder.access$800(this.this$0);
                }
                PcmRecorder.access$900(this.this$0);
                return;
            }
            if (i == 1) {
                PcmRecorder.access$1000(this.this$0, ((Boolean) message.obj).booleanValue());
            } else {
                if (i != 2) {
                    return;
                }
                PcmRecorder.access$1100(this.this$0);
            }
        } catch (Exception e) {
            Log.e("PcmRecorder", "Exception：" + e.getMessage());
            if (PcmRecorder.access$1200(this.this$0) != null) {
                PcmRecorder.access$1200(this.this$0).onError(new SpeechError(ErrorCode.ERROR_AUDIO_RECORD));
            }
        }
    }
}
