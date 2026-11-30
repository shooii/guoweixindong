package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$6 implements Callable<Void> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ User val$finalUser;
    final /* synthetic */ Conversation val$thisConv;

    public Conversation$6(Conversation conversation, User user, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$finalUser = user;
        this.val$thisConv = conversation2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Conversation.access$300(this.val$thisConv, new Conversation$6$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
