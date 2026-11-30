package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KeywordRecognizer$1 implements Callable<KeywordRecognitionResult> {
    final /* synthetic */ KeywordRecognizer this$0;
    final /* synthetic */ KeywordRecognitionModel val$model;

    public KeywordRecognizer$1(KeywordRecognizer keywordRecognizer, KeywordRecognitionModel keywordRecognitionModel) {
        this.this$0 = keywordRecognizer;
        this.val$model = keywordRecognitionModel;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public KeywordRecognitionResult call() {
        IntRef intRef = new IntRef(0L);
        KeywordRecognizer keywordRecognizer = this.this$0;
        Contracts.throwIfFail(KeywordRecognizer.access$100(keywordRecognizer, KeywordRecognizer.access$000(keywordRecognizer), this.val$model.getImpl(), intRef));
        return new KeywordRecognitionResult(intRef.getValue());
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ KeywordRecognitionResult call() throws Exception {
        return call();
    }
}
