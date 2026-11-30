package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$7 implements Callable<Void> {
    final /* synthetic */ Meeting this$0;
    final /* synthetic */ Participant val$finalParticipant;
    final /* synthetic */ Meeting val$thisMeeting;

    public Meeting$7(Meeting meeting, Participant participant, Meeting meeting2) {
        this.this$0 = meeting;
        this.val$finalParticipant = participant;
        this.val$thisMeeting = meeting2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Meeting.access$300(this.val$thisMeeting, new Meeting$7$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
