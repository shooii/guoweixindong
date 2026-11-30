package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$4 implements Callable<Void> {
    final /* synthetic */ ConversationTranslator this$0;
    final /* synthetic */ String val$message;
    final /* synthetic */ ConversationTranslator val$thisReco;

    public ConversationTranslator$4(ConversationTranslator conversationTranslator, ConversationTranslator conversationTranslator2, String str) {
        this.this$0 = conversationTranslator;
        this.val$thisReco = conversationTranslator2;
        this.val$message = str;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        ConversationTranslator.access$200(this.val$thisReco, new ConversationTranslator$4$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
