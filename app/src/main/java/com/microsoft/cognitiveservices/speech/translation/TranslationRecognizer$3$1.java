package com.microsoft.cognitiveservices.speech.translation;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TranslationRecognizer$3$1 implements Runnable {
    final /* synthetic */ TranslationRecognizer$3 this$1;

    public TranslationRecognizer$3$1(TranslationRecognizer$3 translationRecognizer$3) {
        this.this$1 = translationRecognizer$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        TranslationRecognizer$3 translationRecognizer$3 = this.this$1;
        TranslationRecognizer.access$400(translationRecognizer$3.val$thisReco, translationRecognizer$3.this$0.getImpl());
    }
}
