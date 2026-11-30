package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$17 implements Callable<Void> {
    final /* synthetic */ Conversation this$0;
    final /* synthetic */ String val$finalUserId;
    final /* synthetic */ Conversation val$thisConv;

    public Conversation$17(Conversation conversation, String str, Conversation conversation2) {
        this.this$0 = conversation;
        this.val$finalUserId = str;
        this.val$thisConv = conversation2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Conversation.access$300(this.val$thisConv, new Conversation$17$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
