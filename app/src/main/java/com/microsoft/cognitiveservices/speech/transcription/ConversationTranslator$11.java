package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$11 implements Runnable {
    final /* synthetic */ ConversationTranslator this$0;
    final /* synthetic */ ConversationTranslator val$_this;

    public ConversationTranslator$11(ConversationTranslator conversationTranslator, ConversationTranslator conversationTranslator2) {
        this.this$0 = conversationTranslator;
        this.val$_this = conversationTranslator2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator.conversationTranslatorObjects.add(this.val$_this);
        Contracts.throwIfFail(ConversationTranslator.access$1200(this.this$0, ConversationTranslator.access$000(this.val$_this).getValue()));
    }
}
