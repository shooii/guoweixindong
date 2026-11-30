package com.microsoft.cognitiveservices.speech.translation;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TranslationRecognizer$3 implements Callable<Void> {
    final /* synthetic */ TranslationRecognizer this$0;
    final /* synthetic */ TranslationRecognizer val$thisReco;

    public TranslationRecognizer$3(TranslationRecognizer translationRecognizer, TranslationRecognizer translationRecognizer2) {
        this.this$0 = translationRecognizer;
        this.val$thisReco = translationRecognizer2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        TranslationRecognizer.access$500(this.val$thisReco, new TranslationRecognizer$3$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
