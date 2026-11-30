package com.microsoft.cognitiveservices.speech.translation;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TranslationRecognizer$1$1 implements Runnable {
    final /* synthetic */ TranslationRecognizer$1 this$1;
    final /* synthetic */ TranslationRecognitionResult[] val$result;

    public TranslationRecognizer$1$1(TranslationRecognizer$1 translationRecognizer$1, TranslationRecognitionResult[] translationRecognitionResultArr) {
        this.this$1 = translationRecognizer$1;
        this.val$result = translationRecognitionResultArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$result[0] = new TranslationRecognitionResult(TranslationRecognizer.access$000(this.this$1.val$thisReco));
    }
}
