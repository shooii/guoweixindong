package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$7$1 implements Runnable {
    final /* synthetic */ Meeting$7 this$1;

    public Meeting$7$1(Meeting$7 meeting$7) {
        this.this$1 = meeting$7;
    }

    @Override // java.lang.Runnable
    public void run() {
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$600(meeting, Meeting.access$100(meeting), this.this$1.val$finalParticipant.getImpl()));
    }
}
