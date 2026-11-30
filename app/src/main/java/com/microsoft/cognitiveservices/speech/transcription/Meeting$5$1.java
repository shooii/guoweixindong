package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$5$1 implements Runnable {
    final /* synthetic */ Meeting$5 this$1;

    public Meeting$5$1(Meeting$5 meeting$5) {
        this.this$1 = meeting$5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$400(meeting, Meeting.access$100(meeting), this.this$1.val$user.getImpl()));
    }
}
