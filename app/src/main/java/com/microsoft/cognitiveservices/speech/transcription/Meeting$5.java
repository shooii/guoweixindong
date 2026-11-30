package com.microsoft.cognitiveservices.speech.transcription;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$5 implements Callable<User> {
    final /* synthetic */ Meeting this$0;
    final /* synthetic */ Meeting val$thisMeeting;
    final /* synthetic */ User val$user;

    public Meeting$5(Meeting meeting, User user, Meeting meeting2) {
        this.this$0 = meeting;
        this.val$user = user;
        this.val$thisMeeting = meeting2;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public User call() {
        Meeting.access$300(this.val$thisMeeting, new Meeting$5$1(this));
        return this.val$user;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ User call() throws Exception {
        return call();
    }
}
