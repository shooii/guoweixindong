package com.microsoft.cognitiveservices.speech.translation;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TranslationRecognizer$1 implements Callable<TranslationRecognitionResult> {
    final /* synthetic */ TranslationRecognizer this$0;
    final /* synthetic */ TranslationRecognizer val$thisReco;

    public TranslationRecognizer$1(TranslationRecognizer translationRecognizer, TranslationRecognizer translationRecognizer2) {
        this.this$0 = translationRecognizer;
        this.val$thisReco = translationRecognizer2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public TranslationRecognitionResult call() {
        TranslationRecognitionResult[] translationRecognitionResultArr = new TranslationRecognitionResult[1];
        TranslationRecognizer.access$100(this.val$thisReco, new TranslationRecognizer$1$1(this, translationRecognitionResultArr));
        return translationRecognitionResultArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ TranslationRecognitionResult call() throws Exception {
        return call();
    }
}
