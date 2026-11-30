package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$4$1 implements Runnable {
    final /* synthetic */ SpeechRecognizer$4 this$1;

    public SpeechRecognizer$4$1(SpeechRecognizer$4 speechRecognizer$4) {
        this.this$1 = speechRecognizer$4;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechRecognizer$4 speechRecognizer$4 = this.this$1;
        speechRecognizer$4.val$thisReco.startKeywordRecognition(speechRecognizer$4.this$0.getImpl(), this.this$1.val$model2.getImpl());
    }
}
