package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$6$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$6 this$1;

    public ConversationTranslator$6$1(ConversationTranslator$6 conversationTranslator$6) {
        this.this$1 = conversationTranslator$6;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$6 conversationTranslator$6 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$700(conversationTranslator$6.val$thisReco, ConversationTranslator.access$000(conversationTranslator$6.this$0)));
    }
}
