package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$4$1 implements Runnable {
    final /* synthetic */ MeetingTranscriber$4 this$1;

    public MeetingTranscriber$4$1(MeetingTranscriber$4 meetingTranscriber$4) {
        this.this$1 = meetingTranscriber$4;
    }

    @Override // java.lang.Runnable
    public void run() {
        MeetingTranscriber$4 meetingTranscriber$4 = this.this$1;
        MeetingTranscriber.access$600(meetingTranscriber$4.val$thisReco, meetingTranscriber$4.this$0.getImpl());
    }
}
