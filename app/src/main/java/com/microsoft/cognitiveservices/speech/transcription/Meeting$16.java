package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$16 implements Callable<Void> {
    final /* synthetic */ Meeting this$0;
    final /* synthetic */ String val$finalUserId;
    final /* synthetic */ Meeting val$thisMeeting;

    public Meeting$16(Meeting meeting, String str, Meeting meeting2) {
        this.this$0 = meeting;
        this.val$finalUserId = str;
        this.val$thisMeeting = meeting2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        Meeting.access$300(this.val$thisMeeting, new Meeting$16$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
