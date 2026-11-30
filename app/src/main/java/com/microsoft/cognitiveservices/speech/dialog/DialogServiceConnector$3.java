package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.StringRef;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$3 implements Callable<String> {
    final /* synthetic */ DialogServiceConnector this$0;
    final /* synthetic */ String val$activity;

    public DialogServiceConnector$3(DialogServiceConnector dialogServiceConnector, String str) {
        this.this$0 = dialogServiceConnector;
        this.val$activity = str;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public String call2() {
        StringRef stringRef = new StringRef("");
        DialogServiceConnector dialogServiceConnector = this.this$0;
        Contracts.throwIfFail(DialogServiceConnector.access$300(dialogServiceConnector, DialogServiceConnector.access$000(dialogServiceConnector), stringRef, this.val$activity));
        return stringRef.getValue();
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ String call() throws Exception {
        return call2();
    }
}
