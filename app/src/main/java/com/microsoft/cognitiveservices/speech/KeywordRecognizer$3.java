package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KeywordRecognizer$3 implements Runnable {
    final /* synthetic */ KeywordRecognizer this$0;
    final /* synthetic */ KeywordRecognizer val$_this;

    public KeywordRecognizer$3(KeywordRecognizer keywordRecognizer, KeywordRecognizer keywordRecognizer2) {
        this.this$0 = keywordRecognizer;
        this.val$_this = keywordRecognizer2;
    }

    @Override // java.lang.Runnable
    public void run() {
        KeywordRecognizer.keywordRecognizerObjects.add(this.val$_this);
        Contracts.throwIfFail(KeywordRecognizer.access$300(this.this$0, KeywordRecognizer.access$000(this.val$_this).getValue()));
    }
}
