package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechRecognizer$12 implements Runnable {
    final /* synthetic */ SpeechRecognizer this$0;
    final /* synthetic */ SpeechRecognizer val$_this;

    public SpeechRecognizer$12(SpeechRecognizer speechRecognizer, SpeechRecognizer speechRecognizer2) {
        this.this$0 = speechRecognizer;
        this.val$_this = speechRecognizer2;
    }

    @Override // java.lang.Runnable
    public void run() {
        SpeechRecognizer.speechRecognizerObjects.add(this.val$_this);
        Contracts.throwIfFail(this.this$0.speechStartDetectedSetCallback(this.val$_this.getImpl().getValue()));
    }
}
