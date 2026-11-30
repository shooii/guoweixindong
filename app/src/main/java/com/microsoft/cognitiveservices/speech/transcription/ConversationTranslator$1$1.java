package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$1$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$1 this$1;

    public ConversationTranslator$1$1(ConversationTranslator$1 conversationTranslator$1) {
        this.this$1 = conversationTranslator$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$1 conversationTranslator$1 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$100(conversationTranslator$1.val$thisReco, ConversationTranslator.access$000(conversationTranslator$1.this$0), this.this$1.val$thisConv.getImpl(), this.this$1.val$nickname));
    }
}
