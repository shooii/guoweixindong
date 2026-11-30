package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$5 implements Callable<User> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ Conversation val$thisConv;
    final /* synthetic */ User val$user;

    public Conversation$5(Conversation conversation, User user, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$user = user;
        this.val$thisConv = conversation2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public User call() {
        Conversation.access$300(this.val$thisConv, new Conversation$5$1(this));
        return this.val$user;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ User call() throws Exception {
        return call();
    }
}
