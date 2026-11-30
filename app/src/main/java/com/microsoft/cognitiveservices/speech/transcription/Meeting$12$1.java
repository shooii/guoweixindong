package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$12$1 implements Runnable {
    final /* synthetic */ Meeting$12 this$1;

    public Meeting$12$1(Meeting$12 meeting$12) {
        this.this$1 = meeting$12;
    }

    @Override // java.lang.Runnable
    public void run() {
        Meeting meeting = this.this$1.this$0;
        Contracts.throwIfFail(Meeting.access$1100(meeting, Meeting.access$100(meeting)));
    }
}
