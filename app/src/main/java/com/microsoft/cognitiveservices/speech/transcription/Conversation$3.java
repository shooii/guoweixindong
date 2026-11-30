package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$3 implements Callable<Participant> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ Participant val$finalParticipant;
    final /* synthetic */ Conversation val$thisConv;

    public Conversation$3(Conversation conversation, Participant participant, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$finalParticipant = participant;
        this.val$thisConv = conversation2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Participant call() {
        Conversation.access$300(this.val$thisConv, new Conversation$3$1(this));
        return this.val$finalParticipant;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Participant call() throws Exception {
        return call();
    }
}
