package com.microsoft.cognitiveservices.speech;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesizer$7 implements Callable<Void> {
    final /* synthetic */ SpeechSynthesizer this$0;
    final /* synthetic */ SpeechSynthesizer val$thisSync;

    public SpeechSynthesizer$7(SpeechSynthesizer speechSynthesizer, SpeechSynthesizer speechSynthesizer2) {
        this.this$0 = speechSynthesizer;
        this.val$thisSync = speechSynthesizer2;
    }

    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: call, reason: avoid collision after fix types in other method */
    public Void call2() {
        SpeechSynthesizer.access$200(this.val$thisSync, new SpeechSynthesizer$7$1(this));
        return null;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Void call() throws Exception {
        return call2();
    }
}
