package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$8$1 implements Runnable {
    final /* synthetic */ SpeechSynthesizer$8 this$1;
    final /* synthetic */ SynthesisVoicesResult[] val$result;

    public SpeechSynthesizer$8$1(SpeechSynthesizer$8 speechSynthesizer$8, SynthesisVoicesResult[] synthesisVoicesResultArr) {
        this.this$1 = speechSynthesizer$8;
        this.val$result = synthesisVoicesResultArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        IntRef intRef = new IntRef(0L);
        SpeechSynthesizer speechSynthesizer = this.this$1.this$0;
        Contracts.throwIfFail(SpeechSynthesizer.access$900(speechSynthesizer, SpeechSynthesizer.access$000(speechSynthesizer), this.this$1.val$finalLocale, intRef));
        this.val$result[0] = new SynthesisVoicesResult(intRef);
    }
}
