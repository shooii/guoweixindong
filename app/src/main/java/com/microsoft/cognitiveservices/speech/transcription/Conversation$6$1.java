package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$6$1 implements Runnable {
    final /* synthetic */ Conversation$6 this$1;

    public Conversation$6$1(Conversation$6 conversation$6) {
        this.this$1 = conversation$6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$500(conversation, Conversation.access$100(conversation), this.this$1.val$finalUser.getImpl()));
    }
}
