package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$4 implements Callable<Participant> {
    final /* synthetic */ Meeting this$0;
    final /* synthetic */ Meeting val$thisMeeting;
    final /* synthetic */ String val$userId;

    public Meeting$4(Meeting meeting, String str, Meeting meeting2) {
        this.this$0 = meeting;
        this.val$userId = str;
        this.val$thisMeeting = meeting2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Participant call() {
        Participant[] participantArr = new Participant[1];
        Meeting.access$300(this.val$thisMeeting, new Meeting$4$1(this, participantArr));
        return participantArr[0];
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Participant call() throws Exception {
        return call();
    }
}
