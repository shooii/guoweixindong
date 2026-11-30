package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$11 implements Runnable {
    final /* synthetic */ MeetingTranscriber this$0;
    final /* synthetic */ MeetingTranscriber val$_this;

    public MeetingTranscriber$11(MeetingTranscriber meetingTranscriber, MeetingTranscriber meetingTranscriber2) {
        this.this$0 = meetingTranscriber;
        this.val$_this = meetingTranscriber2;
    }

    @Override // java.lang.Runnable
    public void run() {
        MeetingTranscriber.meetingTranscriberObjects.add(this.val$_this);
        Contracts.throwIfFail(MeetingTranscriber.access$1400(this.this$0, this.val$_this.getImpl().getValue()));
    }
}
