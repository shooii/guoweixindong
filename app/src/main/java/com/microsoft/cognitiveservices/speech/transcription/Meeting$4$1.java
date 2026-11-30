package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$4$1 implements Runnable {
    final /* synthetic */ Meeting$4 this$1;
    final /* synthetic */ Participant[] val$result;

    public Meeting$4$1(Meeting$4 meeting$4, Participant[] participantArr) {
        this.this$1 = meeting$4;
        this.val$result = participantArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Participant participantFrom = Participant.from(this.this$1.val$userId);
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$200(meeting, Meeting.access$100(meeting), participantFrom.getImpl()));
        this.val$result[0] = participantFrom;
    }
}
