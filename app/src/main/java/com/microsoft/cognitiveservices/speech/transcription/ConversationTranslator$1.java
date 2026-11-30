package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$1 implements Callable<Void> {
    final /* synthetic */ ConversationTranslator this$0;
    final /* synthetic */ String val$nickname;
    final /* synthetic */ Conversation val$thisConv;
    final /* synthetic */ ConversationTranslator val$thisReco;

    public ConversationTranslator$1(ConversationTranslator conversationTranslator, ConversationTranslator conversationTranslator2, Conversation conversation, String str) {
        this.this$0 = conversationTranslator;
        this.val$thisReco = conversationTranslator2;
        this.val$thisConv = conversation;
        this.val$nickname = str;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        ConversationTranslator.access$200(this.val$thisReco, new ConversationTranslator$1$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
