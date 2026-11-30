package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranscriber$2$1 implements Runnable {
    final /* synthetic */ ConversationTranscriber$2 this$1;

    public ConversationTranscriber$2$1(ConversationTranscriber$2 conversationTranscriber$2) {
        this.this$1 = conversationTranscriber$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationTranscriber$2 conversationTranscriber$2 = this.this$1;
        ConversationTranscriber.access$200(conversationTranscriber$2.val$thisReco, conversationTranscriber$2.this$0.getImpl());
    }
}
