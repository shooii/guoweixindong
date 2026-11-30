package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$8 implements Callable<SynthesisVoicesResult> {
    final /* synthetic */ SpeechSynthesizer this$0;
    final /* synthetic */ String val$finalLocale;
    final /* synthetic */ SpeechSynthesizer val$thisSynth;

    public SpeechSynthesizer$8(SpeechSynthesizer speechSynthesizer, String str, SpeechSynthesizer speechSynthesizer2) {
        this.this$0 = speechSynthesizer;
        this.val$finalLocale = str;
        this.val$thisSynth = speechSynthesizer2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public SynthesisVoicesResult call() {
        SynthesisVoicesResult[] synthesisVoicesResultArr = new SynthesisVoicesResult[1];
        SpeechSynthesizer.access$200(this.val$thisSynth, new SpeechSynthesizer$8$1(this, synthesisVoicesResultArr));
        return synthesisVoicesResultArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ SynthesisVoicesResult call() throws Exception {
        return call();
    }
}
