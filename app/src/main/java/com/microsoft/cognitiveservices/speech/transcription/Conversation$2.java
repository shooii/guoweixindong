package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$2 implements Callable<Conversation> {
    final /* synthetic */ String val$finalConversationId;
    final /* synthetic */ SpeechConfig val$finalSpeechConfig;

    public Conversation$2(SpeechConfig speechConfig, String str) {
        this.val$finalSpeechConfig = speechConfig;
        this.val$finalConversationId = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Conversation call() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(Conversation.access$000(intRef, this.val$finalSpeechConfig.getImpl(), this.val$finalConversationId));
        return new Conversation(intRef.getValue());
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Conversation call() throws Exception {
        return call();
    }
}
