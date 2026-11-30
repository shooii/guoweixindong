package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$5 implements Callable<SpeechSynthesisResult> {
    final /* synthetic */ SpeechSynthesizer this$0;
    final /* synthetic */ String val$finalSsml;
    final /* synthetic */ SpeechSynthesizer val$thisSynth;

    public SpeechSynthesizer$5(SpeechSynthesizer speechSynthesizer, String str, SpeechSynthesizer speechSynthesizer2) {
        this.this$0 = speechSynthesizer;
        this.val$finalSsml = str;
        this.val$thisSynth = speechSynthesizer2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public SpeechSynthesisResult call() {
        SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
        SpeechSynthesizer.access$200(this.val$thisSynth, new SpeechSynthesizer$5$1(this, speechSynthesisResultArr));
        return speechSynthesisResultArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ SpeechSynthesisResult call() throws Exception {
        return call();
    }
}
