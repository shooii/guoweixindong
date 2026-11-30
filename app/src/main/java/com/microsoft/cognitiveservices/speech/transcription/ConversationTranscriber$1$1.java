package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranscriber$1$1 implements Runnable {
    final /* synthetic */ ConversationTranscriber$1 this$1;

    public ConversationTranscriber$1$1(ConversationTranscriber$1 conversationTranscriber$1) {
        this.this$1 = conversationTranscriber$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranscriber$1 conversationTranscriber$1 = this.this$1;
        ConversationTranscriber.access$000(conversationTranscriber$1.val$thisReco, conversationTranscriber$1.this$0.getImpl());
    }
}
