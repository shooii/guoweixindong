package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$2 implements Callable<Void> {
    final /* synthetic */ DialogServiceConnector this$0;

    public DialogServiceConnector$2(DialogServiceConnector dialogServiceConnector) {
        this.this$0 = dialogServiceConnector;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        DialogServiceConnector dialogServiceConnector = this.this$0;
        Contracts.throwIfFail(DialogServiceConnector.access$200(dialogServiceConnector, DialogServiceConnector.access$000(dialogServiceConnector)));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
