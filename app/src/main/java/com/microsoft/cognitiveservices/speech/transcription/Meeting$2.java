package com.microsoft.cognitiveservices.speech.transcription;

import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.util.Contracts;
import com.microsoft.cognitiveservices.speech.util.IntRef;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Meeting$2 implements Callable<Meeting> {
    final /* synthetic */ String val$finalMeetingId;
    final /* synthetic */ SpeechConfig val$finalSpeechConfig;

    public Meeting$2(SpeechConfig speechConfig, String str) {
        this.val$finalSpeechConfig = speechConfig;
        this.val$finalMeetingId = str;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.concurrent.Callable
    public Meeting call() {
        IntRef intRef = new IntRef(0L);
        Contracts.throwIfFail(Meeting.access$000(intRef, this.val$finalSpeechConfig.getImpl(), this.val$finalMeetingId));
        return new Meeting(intRef.getValue());
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Meeting call() throws Exception {
        return call();
    }
}
