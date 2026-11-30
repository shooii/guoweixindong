package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ConversationTranscriber$1 implements Callable<Void> {
    final /* synthetic */ ConversationTranscriber this$0;
    final /* synthetic */ ConversationTranscriber val$thisReco;

    public ConversationTranscriber$1(ConversationTranscriber conversationTranscriber, ConversationTranscriber conversationTranscriber2) {
        this.this$0 = conversationTranscriber;
        this.val$thisReco = conversationTranscriber2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        ConversationTranscriber.access$100(this.val$thisReco, new ConversationTranscriber$1$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
