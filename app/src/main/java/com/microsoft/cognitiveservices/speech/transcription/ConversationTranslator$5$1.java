package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$5$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$5 this$1;

    public ConversationTranslator$5$1(ConversationTranslator$5 conversationTranslator$5) {
        this.this$1 = conversationTranslator$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$5 conversationTranslator$5 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$600(conversationTranslator$5.val$thisReco, ConversationTranslator.access$000(conversationTranslator$5.this$0)));
    }
}
