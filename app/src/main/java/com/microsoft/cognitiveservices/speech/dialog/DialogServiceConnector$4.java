package com.microsoft.cognitiveservices.speech.dialog;

import com.microsoft.cognitiveservices.speech.SpeechRecognitionResult;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class DialogServiceConnector$4 implements Callable<SpeechRecognitionResult> {
    final /* synthetic */ DialogServiceConnector this$0;

    public DialogServiceConnector$4(DialogServiceConnector dialogServiceConnector) {
        this.this$0 = dialogServiceConnector;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public SpeechRecognitionResult call() {
        IntRef intRef = new IntRef(0L);
        DialogServiceConnector dialogServiceConnector = this.this$0;
        Contracts.throwIfFail(DialogServiceConnector.access$400(dialogServiceConnector, DialogServiceConnector.access$000(dialogServiceConnector), intRef));
        return new DialogServiceConnector$DialogSpeechRecognitionResult(this.this$0, intRef.getValue());
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ SpeechRecognitionResult call() throws Exception {
        return call();
    }
}
