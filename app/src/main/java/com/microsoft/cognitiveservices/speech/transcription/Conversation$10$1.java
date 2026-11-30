package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$10$1 implements Runnable {
    final /* synthetic */ Conversation$10 this$1;

    public Conversation$10$1(Conversation$10 conversation$10) {
        this.this$1 = conversation$10;
    }

    @Override // java.lang.Runnable
    public void run() {
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$900(conversation, Conversation.access$100(conversation)));
    }
}
