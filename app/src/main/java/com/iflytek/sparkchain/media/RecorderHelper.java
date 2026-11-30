package com.iflytek.sparkchain.media;

import com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener;
import com.iflytek.sparkchain.media.record.PcmRecorder;
import com.iflytek.sparkchain.media.record.PcmRecorder$Builder;
import com.iflytek.sparkchain.media.record.b;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RecorderHelper implements MediaRecorderHelper {
    protected PcmRecorder pcmRecorder = null;

    public static RecorderHelper$Params genFrom(PcmRecorder$Builder pcmRecorder$Builder) {
        return RecorderHelper$Params.builder().source(pcmRecorder$Builder.getAudioSource()).rate(pcmRecorder$Builder.getRate()).channel(pcmRecorder$Builder.getChannel()).format(pcmRecorder$Builder.getAudioFormat()).size(pcmRecorder$Builder.getBufferSize()).listener(pcmRecorder$Builder.getDecibelListener()).build();
    }

    public static RecorderHelper getInst() {
        return RecorderHelper$Holder.access$000();
    }

    private void release() {
        PcmRecorder pcmRecorder = this.pcmRecorder;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(true);
            this.pcmRecorder.releaseRecord();
            this.pcmRecorder = null;
        }
    }

    public void init(RecorderHelper$Params recorderHelper$Params, b bVar) {
        if (this.pcmRecorder == null) {
            this.pcmRecorder = new PcmRecorder(recorderHelper$Params, bVar);
        }
    }

    public void stop() {
        release();
    }

    public static b genFrom(PcmRecorder$PcmRecordListener pcmRecorder$PcmRecordListener) {
        return new RecorderHelper$1(pcmRecorder$PcmRecordListener);
    }
}
