package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$17 implements Runnable {
    final /* synthetic */ DialogServiceConnector this$0;
    final /* synthetic */ DialogServiceConnector val$_this;

    public DialogServiceConnector$17(DialogServiceConnector dialogServiceConnector, DialogServiceConnector dialogServiceConnector2) {
        this.this$0 = dialogServiceConnector;
        this.val$_this = dialogServiceConnector2;
    }

    @Override // java.lang.Runnable
    public void run() {
        DialogServiceConnector.dialogServiceConnectorObjects.add(this.val$_this);
        Contracts.throwIfFail(DialogServiceConnector.access$1700(this.this$0, DialogServiceConnector.access$000(this.val$_this).getValue()));
    }
}
