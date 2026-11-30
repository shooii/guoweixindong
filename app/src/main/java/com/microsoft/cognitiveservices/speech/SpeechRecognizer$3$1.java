package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$3$1 implements Runnable {
    final /* synthetic */ SpeechRecognizer$3 this$1;

    public SpeechRecognizer$3$1(SpeechRecognizer$3 speechRecognizer$3) {
        this.this$1 = speechRecognizer$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechRecognizer$3 speechRecognizer$3 = this.this$1;
        speechRecognizer$3.val$thisReco.stopContinuousRecognition(speechRecognizer$3.this$0.getImpl());
    }
}
