package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Conversation$4$1 implements Runnable {
    final /* synthetic */ Conversation$4 this$1;
    final /* synthetic */ Participant[] val$result;

    public Conversation$4$1(Conversation$4 conversation$4, Participant[] participantArr) {
        this.this$1 = conversation$4;
        this.val$result = participantArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Participant participantFrom = Participant.from(this.this$1.val$userId);
        Conversation conversation = this.this$1.this$0;
        Contracts.throwIfFail(Conversation.access$200(conversation, Conversation.access$100(conversation), participantFrom.getImpl()));
        this.val$result[0] = participantFrom;
    }
}
