package com.microsoft.cognitiveservices.speech.translation;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TranslationRecognizer$11 implements Runnable {
    final /* synthetic */ TranslationRecognizer this$0;
    final /* synthetic */ TranslationRecognizer val$_this;

    public TranslationRecognizer$11(TranslationRecognizer translationRecognizer, TranslationRecognizer translationRecognizer2) {
        this.this$0 = translationRecognizer;
        this.val$_this = translationRecognizer2;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranslationRecognizer.translationRecognizerObjects.add(this.val$_this);
        Contracts.throwIfFail(TranslationRecognizer.access$1300(this.this$0, this.val$_this.getImpl().getValue()));
    }
}
