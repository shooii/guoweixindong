package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$3 implements Callable<SpeechSynthesisResult> {
    final /* synthetic */ SpeechSynthesizer this$0;
    final /* synthetic */ SpeechSynthesisRequest val$request;
    final /* synthetic */ SpeechSynthesizer val$thisSynth;

    public SpeechSynthesizer$3(SpeechSynthesizer speechSynthesizer, SpeechSynthesisRequest speechSynthesisRequest, SpeechSynthesizer speechSynthesizer2) {
        this.this$0 = speechSynthesizer;
        this.val$request = speechSynthesisRequest;
        this.val$thisSynth = speechSynthesizer2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public SpeechSynthesisResult call() {
        SpeechSynthesisResult[] speechSynthesisResultArr = new SpeechSynthesisResult[1];
        SpeechSynthesizer.access$200(this.val$thisSynth, new SpeechSynthesizer$3$1(this, speechSynthesisResultArr));
        return speechSynthesisResultArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ SpeechSynthesisResult call() throws Exception {
        return call();
    }
}
