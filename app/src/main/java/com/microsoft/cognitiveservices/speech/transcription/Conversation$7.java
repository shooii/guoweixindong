package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$7 implements Callable<Void> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ Participant val$finalParticipant;
    final /* synthetic */ Conversation val$thisConv;

    public Conversation$7(Conversation conversation, Participant participant, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$finalParticipant = participant;
        this.val$thisConv = conversation2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Conversation.access$300(this.val$thisConv, new Conversation$7$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
