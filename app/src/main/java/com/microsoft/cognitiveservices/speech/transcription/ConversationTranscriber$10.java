package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranscriber$10 implements Runnable {
    final /* synthetic */ ConversationTranscriber this$0;
    final /* synthetic */ ConversationTranscriber val$_this;

    public ConversationTranscriber$10(ConversationTranscriber conversationTranscriber, ConversationTranscriber conversationTranscriber2) {
        this.this$0 = conversationTranscriber;
        this.val$_this = conversationTranscriber2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranscriber.conversationTranscriberObjects.add(this.val$_this);
        Contracts.throwIfFail(ConversationTranscriber.access$1100(this.this$0, this.val$_this.getImpl().getValue()));
    }
}
