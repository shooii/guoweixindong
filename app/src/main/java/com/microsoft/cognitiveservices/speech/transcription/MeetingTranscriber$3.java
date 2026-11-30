package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class MeetingTranscriber$3 implements Callable<Void> {
    final /* synthetic */ MeetingTranscriber this$0;
    final /* synthetic */ MeetingTranscriber val$thisReco;

    public MeetingTranscriber$3(MeetingTranscriber meetingTranscriber, MeetingTranscriber meetingTranscriber2) {
        this.this$0 = meetingTranscriber;
        this.val$thisReco = meetingTranscriber2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        MeetingTranscriber.access$500(this.val$thisReco, new MeetingTranscriber$3$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
