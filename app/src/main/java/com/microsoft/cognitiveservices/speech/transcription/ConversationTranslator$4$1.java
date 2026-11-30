package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$4$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$4 this$1;

    public ConversationTranslator$4$1(ConversationTranslator$4 conversationTranslator$4) {
        this.this$1 = conversationTranslator$4;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$4 conversationTranslator$4 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$500(conversationTranslator$4.val$thisReco, ConversationTranslator.access$000(conversationTranslator$4.this$0), this.this$1.val$message));
    }
}
