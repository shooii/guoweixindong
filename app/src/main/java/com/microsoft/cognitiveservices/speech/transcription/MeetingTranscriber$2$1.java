package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$2$1 implements Runnable {
    final /* synthetic */ MeetingTranscriber$2 this$1;

    public MeetingTranscriber$2$1(MeetingTranscriber$2 meetingTranscriber$2) {
        this.this$1 = meetingTranscriber$2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MeetingTranscriber$2 meetingTranscriber$2 = this.this$1;
        MeetingTranscriber.access$200(meetingTranscriber$2.val$thisReco, meetingTranscriber$2.this$0.getImpl());
    }
}
