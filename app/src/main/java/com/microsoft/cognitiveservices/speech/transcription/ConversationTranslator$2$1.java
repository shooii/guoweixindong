package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.SafeHandle;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranslator$2$1 implements Runnable {
    final /* synthetic */ ConversationTranslator$2 this$1;

    public ConversationTranslator$2$1(ConversationTranslator$2 conversationTranslator$2) {
        this.this$1 = conversationTranslator$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranslator$2 conversationTranslator$2 = this.this$1;
        ConversationTranslator conversationTranslator = conversationTranslator$2.val$thisReco;
        SafeHandle safeHandleAccess$000 = ConversationTranslator.access$000(conversationTranslator$2.this$0);
        ConversationTranslator$2 conversationTranslator$3 = this.this$1;
        Contracts.throwIfFail(ConversationTranslator.access$300(conversationTranslator, safeHandleAccess$000, conversationTranslator$3.val$conversationId, conversationTranslator$3.val$nickname, conversationTranslator$3.val$language));
    }
}
