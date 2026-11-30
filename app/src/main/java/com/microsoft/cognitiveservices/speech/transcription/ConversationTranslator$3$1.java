package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$3$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$3 this$1;

    public ConversationTranslator$3$1(ConversationTranslator$3 conversationTranslator$3) {
        this.this$1 = conversationTranslator$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$3 conversationTranslator$3 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$400(conversationTranslator$3.val$thisReco, ConversationTranslator.access$000(conversationTranslator$3.this$0)));
    }
}
