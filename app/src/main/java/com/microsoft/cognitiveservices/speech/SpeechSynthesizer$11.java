package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$11 implements Runnable {
    final /* synthetic */ SpeechSynthesizer this$0;
    final /* synthetic */ SpeechSynthesizer val$_this;

    public SpeechSynthesizer$11(SpeechSynthesizer speechSynthesizer, SpeechSynthesizer speechSynthesizer2) {
        this.this$0 = speechSynthesizer;
        this.val$_this = speechSynthesizer2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechSynthesizer.access$1000().add(this.val$_this);
        Contracts.throwIfFail(SpeechSynthesizer.access$1300(this.this$0, SpeechSynthesizer.access$000(this.val$_this)));
    }
}
