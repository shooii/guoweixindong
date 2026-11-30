package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$5$1 implements Runnable {
    final /* synthetic */ Conversation$5 this$1;

    public Conversation$5$1(Conversation$5 conversation$5) {
        this.this$1 = conversation$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$400(conversation, Conversation.access$100(conversation), this.this$1.val$user.getImpl()));
    }
}
