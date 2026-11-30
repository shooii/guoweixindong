package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$6$1 implements Runnable {
    final /* synthetic */ Meeting$6 this$1;

    public Meeting$6$1(Meeting$6 meeting$6) {
        this.this$1 = meeting$6;
    }

    @Override // java.lang.Runnable
    public void run() {
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$500(meeting, Meeting.access$100(meeting), this.this$1.val$finalUser.getImpl()));
    }
}
