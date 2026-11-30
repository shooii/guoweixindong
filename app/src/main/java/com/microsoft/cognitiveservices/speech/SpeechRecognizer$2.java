package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$2 implements Callable<Void> {
    final /* synthetic */ SpeechRecognizer this$0;
    final /* synthetic */ SpeechRecognizer val$thisReco;

    public SpeechRecognizer$2(SpeechRecognizer speechRecognizer, SpeechRecognizer speechRecognizer2) {
        this.this$0 = speechRecognizer;
        this.val$thisReco = speechRecognizer2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        this.val$thisReco.doAsyncRecognitionAction(new SpeechRecognizer$2$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
