package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$4 implements Callable<Participant> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ Conversation val$thisConv;
    final /* synthetic */ String val$userId;

    public Conversation$4(Conversation conversation, String str, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$userId = str;
        this.val$thisConv = conversation2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Participant call() {
        Participant[] participantArr = new Participant[1];
        Conversation.access$300(this.val$thisConv, new Conversation$4$1(this, participantArr));
        return participantArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Participant call() throws Exception {
        return call();
    }
}
