package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$3 implements Callable<Participant> {
    final /* synthetic */ Meeting this$0;
    final /* synthetic */ Participant val$finalParticipant;
    final /* synthetic */ Meeting val$thisMeeting;

    public Meeting$3(Meeting meeting, Participant participant, Meeting meeting2) {
        this.this$0 = meeting;
        this.val$finalParticipant = participant;
        this.val$thisMeeting = meeting2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Participant call() {
        Meeting.access$300(this.val$thisMeeting, new Meeting$3$1(this));
        return this.val$finalParticipant;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Participant call() throws Exception {
        return call();
    }
}
