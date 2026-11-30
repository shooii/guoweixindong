package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$7$1 implements Runnable {
    final /* synthetic */ Conversation$7 this$1;

    public Conversation$7$1(Conversation$7 conversation$7) {
        this.this$1 = conversation$7;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$600(conversation, Conversation.access$100(conversation), this.this$1.val$finalParticipant.getImpl()));
    }
}
