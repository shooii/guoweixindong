package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$5$1 implements Runnable {
    final /* synthetic */ SpeechRecognizer$5 this$1;

    public SpeechRecognizer$5$1(SpeechRecognizer$5 speechRecognizer$5) {
        this.this$1 = speechRecognizer$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechRecognizer$5 speechRecognizer$5 = this.this$1;
        speechRecognizer$5.val$thisReco.stopKeywordRecognition(speechRecognizer$5.this$0.getImpl());
    }
}
