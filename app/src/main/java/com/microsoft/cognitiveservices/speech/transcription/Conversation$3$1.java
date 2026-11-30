package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$3$1 implements Runnable {
    final /* synthetic */ Conversation$3 this$1;

    public Conversation$3$1(Conversation$3 conversation$3) {
        this.this$1 = conversation$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$200(conversation, Conversation.access$100(conversation), this.this$1.val$finalParticipant.getImpl()));
    }
}
