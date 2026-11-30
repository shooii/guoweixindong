package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$5 implements Callable<Void> {
    final /* synthetic */ ConversationTranslator this$0;
    final /* synthetic */ ConversationTranslator val$thisReco;

    public ConversationTranslator$5(ConversationTranslator conversationTranslator, ConversationTranslator conversationTranslator2) {
        this.this$0 = conversationTranslator;
        this.val$thisReco = conversationTranslator2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        ConversationTranslator.access$200(this.val$thisReco, new ConversationTranslator$5$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
