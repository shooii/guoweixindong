package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$6 implements Callable<Void> {
    final /* synthetic */ DialogServiceConnector this$0;
    final /* synthetic */ DialogServiceConnector val$thisConnector;

    public DialogServiceConnector$6(DialogServiceConnector dialogServiceConnector, DialogServiceConnector dialogServiceConnector2) {
        this.this$0 = dialogServiceConnector;
        this.val$thisConnector = dialogServiceConnector2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        DialogServiceConnector dialogServiceConnector = this.val$thisConnector;
        Contracts.throwIfFail(DialogServiceConnector.access$600(dialogServiceConnector, DialogServiceConnector.access$000(dialogServiceConnector)));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
