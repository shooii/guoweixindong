package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$13$1 implements Runnable {
    final /* synthetic */ Meeting$13 this$1;

    public Meeting$13$1(Meeting$13 meeting$13) {
        this.this$1 = meeting$13;
    }

    @Override // java.lang.Runnable
    public void run() {
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$1200(meeting, Meeting.access$100(meeting)));
    }
}
