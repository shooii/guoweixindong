package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$3$1 implements Runnable {
    final /* synthetic */ SpeechSynthesizer$3 this$1;
    final /* synthetic */ SpeechSynthesisResult[] val$result;

    public SpeechSynthesizer$3$1(SpeechSynthesizer$3 speechSynthesizer$3, SpeechSynthesisResult[] speechSynthesisResultArr) {
        this.this$1 = speechSynthesizer$3;
        this.val$result = speechSynthesisResultArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        IntRef intRef = new IntRef(0L);
        SpeechSynthesizer speechSynthesizer = this.this$1.this$0;
        Contracts.throwIfFail(SpeechSynthesizer.access$400(speechSynthesizer, SpeechSynthesizer.access$000(speechSynthesizer), this.this$1.val$request.getRequestHandle(), intRef));
        this.val$result[0] = new SpeechSynthesisResult(intRef);
    }
}
