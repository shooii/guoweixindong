package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KeywordRecognizer$2 implements Callable<Void> {
    final /* synthetic */ KeywordRecognizer this$0;
    final /* synthetic */ KeywordRecognizer val$thisReco;

    public KeywordRecognizer$2(KeywordRecognizer keywordRecognizer, KeywordRecognizer keywordRecognizer2) {
        this.this$0 = keywordRecognizer;
        this.val$thisReco = keywordRecognizer2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        new KeywordRecognizer$2$1(this);
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
