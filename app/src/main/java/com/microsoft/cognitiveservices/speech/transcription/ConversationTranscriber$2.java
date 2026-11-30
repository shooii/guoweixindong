package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranscriber$2 implements Callable<Void> {
    final /* synthetic */ ConversationTranscriber this$0;
    final /* synthetic */ ConversationTranscriber val$thisReco;

    public ConversationTranscriber$2(ConversationTranscriber conversationTranscriber, ConversationTranscriber conversationTranscriber2) {
        this.this$0 = conversationTranscriber;
        this.val$thisReco = conversationTranscriber2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        ConversationTranscriber.access$300(this.val$thisReco, new ConversationTranscriber$2$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
