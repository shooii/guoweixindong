package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$1$1 implements Runnable {
    final /* synthetic */ SpeechRecognizer$1 this$1;
    final /* synthetic */ SpeechRecognitionResult[] val$result;

    public SpeechRecognizer$1$1(SpeechRecognizer$1 speechRecognizer$1, SpeechRecognitionResult[] speechRecognitionResultArr) {
        this.this$1 = speechRecognizer$1;
        this.val$result = speechRecognitionResultArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.val$result[0] = new SpeechRecognitionResult(this.this$1.val$thisReco.recognize());
    }
}
