package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AudioDataStream$1 implements Callable<Void> {
    final /* synthetic */ AudioDataStream this$0;
    final /* synthetic */ String val$finalFileName;
    final /* synthetic */ AudioDataStream val$thisStream;

    public AudioDataStream$1(AudioDataStream audioDataStream, AudioDataStream audioDataStream2, String str) {
        this.this$0 = audioDataStream;
        this.val$thisStream = audioDataStream2;
        this.val$finalFileName = str;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        AudioDataStream.access$200(this.val$thisStream, new AudioDataStream$1$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
