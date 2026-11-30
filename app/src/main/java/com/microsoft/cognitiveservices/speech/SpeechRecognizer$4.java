package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$4 implements Callable<Void> {
    final /* synthetic */ SpeechRecognizer this$0;
    final /* synthetic */ KeywordRecognitionModel val$model2;
    final /* synthetic */ SpeechRecognizer val$thisReco;

    public SpeechRecognizer$4(SpeechRecognizer speechRecognizer, SpeechRecognizer speechRecognizer2, KeywordRecognitionModel keywordRecognitionModel) {
        this.this$0 = speechRecognizer;
        this.val$thisReco = speechRecognizer2;
        this.val$model2 = keywordRecognitionModel;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        this.val$thisReco.doAsyncRecognitionAction(new SpeechRecognizer$4$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
