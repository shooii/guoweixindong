package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$3$1 implements Runnable {
    final /* synthetic */ MeetingTranscriber$3 this$1;

    public MeetingTranscriber$3$1(MeetingTranscriber$3 meetingTranscriber$3) {
        this.this$1 = meetingTranscriber$3;
    }

    @Override // java.lang.Runnable
    public void run() {
        MeetingTranscriber$3 meetingTranscriber$3 = this.this$1;
        MeetingTranscriber.access$400(meetingTranscriber$3.val$thisReco, meetingTranscriber$3.this$0.getImpl());
    }
}
