package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$16$1 implements Runnable {
    final /* synthetic */ Conversation$16 this$1;

    public Conversation$16$1(Conversation$16 conversation$16) {
        this.this$1 = conversation$16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$1500(conversation, Conversation.access$100(conversation), this.this$1.val$finalUserId));
    }
}
