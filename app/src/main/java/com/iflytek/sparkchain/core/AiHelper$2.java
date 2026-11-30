package com.iflytek.sparkchain.core;

import com.iflytek.sparkchain.media.RecorderHelper$Params;
import com.iflytek.sparkchain.media.listener.DecibelListener;
import com.iflytek.sparkchain.media.speech.SpeechError;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHelper$2 implements com.iflytek.sparkchain.media.record.b {
    final /* synthetic */ AiHelper this$0;
    final /* synthetic */ String val$ability;
    final /* synthetic */ AiHandle val$aiHandle;
    final /* synthetic */ String val$key;
    final /* synthetic */ RecorderHelper$Params val$params;

    public AiHelper$2(AiHelper aiHelper, String str, AiHandle aiHandle, RecorderHelper$Params recorderHelper$Params, String str2) {
        this.this$0 = aiHelper;
        this.val$key = str;
        this.val$aiHandle = aiHandle;
        this.val$params = recorderHelper$Params;
        this.val$ability = str2;
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onBuffer(byte[] bArr, int i, int i2) {
        AiRequest$Builder aiRequest$BuilderBuilder = AiRequest.builder();
        aiRequest$BuilderBuilder.dataStatus(DataStatus.BEGIN);
        aiRequest$BuilderBuilder.audio(this.val$key, bArr);
        int iWrite = this.this$0.write(aiRequest$BuilderBuilder.build(), this.val$aiHandle);
        if (iWrite != 0) {
            if (this.val$params.getListener() != null) {
                this.val$params.getListener().onError(8305, "write failure " + iWrite);
                return;
            }
            return;
        }
        int i3 = this.this$0.read(this.val$ability, this.val$aiHandle);
        if (i3 == 0 || this.val$params.getListener() == null) {
            return;
        }
        this.val$params.getListener().onError(i3, "read failure " + i3);
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onDecibel(int i) {
        if (this.val$params.getListener() != null) {
            this.val$params.getListener().onDecibel(i);
        }
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onError(SpeechError speechError) {
        AiHelper.access$000(this.this$0).set(false);
        speechError.toString();
        if (this.val$params.getListener() != null) {
            this.val$params.getListener().onError(speechError.getErrorCode(), "record failure " + speechError.toString());
        }
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onRelease() {
        int iEnd;
        DecibelListener listener;
        String str;
        if (this.val$aiHandle != null) {
            AiHelper.access$100(this.this$0).remove(this.val$aiHandle.getI());
            iEnd = this.this$0.end(this.val$aiHandle);
            if (iEnd == 0 || this.val$params.getListener() == null) {
                return;
            }
            listener = this.val$params.getListener();
            str = "end failure " + iEnd;
        } else {
            if (this.val$params.getListener() == null) {
                return;
            }
            listener = this.val$params.getListener();
            iEnd = 8305;
            str = "end failure 8305";
        }
        listener.onError(iEnd, str);
    }

    @Override // com.iflytek.sparkchain.media.record.b
    public void onStart(boolean z) {
    }
}
