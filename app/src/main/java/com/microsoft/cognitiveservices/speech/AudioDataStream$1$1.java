package com.microsoft.cognitiveservices.speech;

import com.microsoft.cognitiveservices.speech.util.Contracts;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioDataStream$1$1 implements Runnable {
    final /* synthetic */ AudioDataStream$1 this$1;

    public AudioDataStream$1$1(AudioDataStream$1 audioDataStream$1) {
        this.this$1 = audioDataStream$1;
    }

    @Override // java.lang.Runnable
    public void run() {
        AudioDataStream$1 audioDataStream$1 = this.this$1;
        Contracts.throwIfFail(AudioDataStream.access$100(audioDataStream$1.this$0, AudioDataStream.access$000(audioDataStream$1.val$thisStream), this.this$1.val$finalFileName));
    }
}
