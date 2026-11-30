package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$2$1 implements Runnable {
    final /* synthetic */ SpeechRecognizer$2 this$1;

    public SpeechRecognizer$2$1(SpeechRecognizer$2 speechRecognizer$2) {
        this.this$1 = speechRecognizer$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechRecognizer$2 speechRecognizer$2 = this.this$1;
        speechRecognizer$2.val$thisReco.startContinuousRecognition(speechRecognizer$2.this$0.getImpl());
    }
}
