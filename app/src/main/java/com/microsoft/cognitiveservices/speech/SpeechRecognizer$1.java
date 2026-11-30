package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$1 implements Callable<SpeechRecognitionResult> {
    final /* synthetic */ SpeechRecognizer this$0;
    final /* synthetic */ SpeechRecognizer val$thisReco;

    public SpeechRecognizer$1(SpeechRecognizer speechRecognizer, SpeechRecognizer speechRecognizer2) {
        this.this$0 = speechRecognizer;
        this.val$thisReco = speechRecognizer2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public SpeechRecognitionResult call() {
        SpeechRecognitionResult[] speechRecognitionResultArr = new SpeechRecognitionResult[1];
        this.val$thisReco.doAsyncRecognitionAction(new SpeechRecognizer$1$1(this, speechRecognitionResultArr));
        return speechRecognitionResultArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ SpeechRecognitionResult call() throws Exception {
        return call();
    }
}
