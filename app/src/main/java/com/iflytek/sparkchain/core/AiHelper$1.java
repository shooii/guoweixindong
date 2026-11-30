package com.iflytek.sparkchain.core;

import android.util.Log;
import com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener;
import com.iflytek.sparkchain.core.media.speech.SpeechError;
import com.iflytek.sparkchain.media.record.PcmRecorder$Builder;
import com.umeng.analytics.pro.cl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper$1 implements PcmRecorder$PcmRecordListener {
    final /* synthetic */ AiHelper this$0;
    final /* synthetic */ AiHandle val$aiHandle;
    final /* synthetic */ PcmRecorder$Builder val$builder;
    final /* synthetic */ AiRequest$Builder val$dataBuilder;
    final /* synthetic */ String val$key;
    private int index = 0;
    private byte[] endBuffer = new byte[0];

    public AiHelper$1(AiHelper aiHelper, AiRequest$Builder aiRequest$Builder, String str, AiHandle aiHandle, PcmRecorder$Builder pcmRecorder$Builder) {
        this.this$0 = aiHelper;
        this.val$dataBuilder = aiRequest$Builder;
        this.val$key = str;
        this.val$aiHandle = aiHandle;
        this.val$builder = pcmRecorder$Builder;
    }

    @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener
    public void onDecibel(int i) {
        if (this.val$builder.getDecibelListener() != null) {
            this.val$builder.getDecibelListener().onDecibel(i);
        }
    }

    @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener
    public void onError(SpeechError speechError) {
        AiHelper.access$000(this.this$0).set(false);
        speechError.toString();
        if (this.val$builder.getDecibelListener() != null) {
            this.val$builder.getDecibelListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
        }
    }

    @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i, int i2) {
        int i3;
        int i4 = this.index;
        AiRequest$Builder aiRequest$Builder = this.val$dataBuilder;
        if (i4 > 0) {
            aiRequest$Builder.dataStatus(DataStatus.CONTINUE);
            i3 = 1;
        } else {
            aiRequest$Builder.dataStatus(DataStatus.BEGIN);
            i3 = 0;
        }
        this.val$dataBuilder.audio(this.val$key, bArr);
        this.val$dataBuilder.param(cl.i, i3);
        AiRequest$Builder aiRequest$Builder2 = this.val$dataBuilder;
        aiRequest$Builder2.desc("audio", aiRequest$Builder2);
        int iWrite = this.this$0.write(this.val$dataBuilder.build(), this.val$aiHandle);
        if (iWrite == 0) {
            this.endBuffer = bArr;
            this.index++;
        } else if (this.val$builder.getDecibelListener() != null) {
            this.val$builder.getDecibelListener().onError(iWrite, "write failure " + iWrite);
        }
    }

    @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener
    public void onRecordReleased() {
        if (this.val$aiHandle == null) {
            if (this.val$builder.getDecibelListener() != null) {
                this.val$builder.getDecibelListener().onError(8305, "end failure 8305");
                return;
            }
            return;
        }
        toString();
        this.val$dataBuilder.dataStatus(DataStatus.END);
        this.val$dataBuilder.audio(this.val$key, this.endBuffer);
        this.val$dataBuilder.param(cl.i, 2);
        AiRequest$Builder aiRequest$Builder = this.val$dataBuilder;
        aiRequest$Builder.desc("audio", aiRequest$Builder);
        int iWrite = this.this$0.write(this.val$dataBuilder.build(), this.val$aiHandle);
        if (iWrite == 0) {
            Log.v("AEE", "record " + this.index + " write成功:" + this);
            return;
        }
        if (this.val$builder.getDecibelListener() != null) {
            this.val$builder.getDecibelListener().onError(iWrite, "最后一帧 failure " + iWrite);
        }
    }

    @Override // com.iflytek.sparkchain.core.media.record.PcmRecorder$PcmRecordListener
    public void onRecordStarted(boolean z) {
        toString();
    }
}
