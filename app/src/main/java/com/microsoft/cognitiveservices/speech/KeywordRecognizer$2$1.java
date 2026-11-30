package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KeywordRecognizer$2$1 implements Runnable {
    final /* synthetic */ KeywordRecognizer$2 this$1;

    public KeywordRecognizer$2$1(KeywordRecognizer$2 keywordRecognizer$2) {
        this.this$1 = keywordRecognizer$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        KeywordRecognizer$2 keywordRecognizer$2 = this.this$1;
        KeywordRecognizer.access$200(keywordRecognizer$2.val$thisReco, KeywordRecognizer.access$000(keywordRecognizer$2.this$0));
    }
}
