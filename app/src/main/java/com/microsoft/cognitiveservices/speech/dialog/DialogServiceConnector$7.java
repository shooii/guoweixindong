package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.KeywordRecognitionModel;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$7 implements Callable<Void> {
    final /* synthetic */ DialogServiceConnector this$0;
    final /* synthetic */ KeywordRecognitionModel val$model;

    public DialogServiceConnector$7(DialogServiceConnector dialogServiceConnector, KeywordRecognitionModel keywordRecognitionModel) {
        this.this$0 = dialogServiceConnector;
        this.val$model = keywordRecognitionModel;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        DialogServiceConnector dialogServiceConnector = this.this$0;
        Contracts.throwIfFail(DialogServiceConnector.access$700(dialogServiceConnector, DialogServiceConnector.access$000(dialogServiceConnector), this.val$model.getImpl()));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
