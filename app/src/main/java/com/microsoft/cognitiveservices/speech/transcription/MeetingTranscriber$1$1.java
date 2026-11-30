package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$1$1 implements Runnable {
    final /* synthetic */ MeetingTranscriber$1 this$1;

    public MeetingTranscriber$1$1(MeetingTranscriber$1 meetingTranscriber$1) {
        this.this$1 = meetingTranscriber$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        MeetingTranscriber$1 meetingTranscriber$1 = this.this$1;
        MeetingTranscriber.access$000(meetingTranscriber$1.val$thisReco, meetingTranscriber$1.this$0.getImpl(), this.this$1.val$thisMeeting.getImpl());
    }
}
