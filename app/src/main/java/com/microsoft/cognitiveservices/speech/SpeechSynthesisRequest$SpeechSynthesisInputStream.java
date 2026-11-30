package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SpeechSynthesisRequest$SpeechSynthesisInputStream implements AutoCloseable {
    private SpeechSynthesisRequest parentRequest;
    final /* synthetic */ SpeechSynthesisRequest this$0;

    public SpeechSynthesisRequest$SpeechSynthesisInputStream(SpeechSynthesisRequest speechSynthesisRequest, SpeechSynthesisRequest speechSynthesisRequest2) {
        this.this$0 = speechSynthesisRequest;
        this.parentRequest = speechSynthesisRequest2;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        this.parentRequest.finishInput();
    }

    public void write(String str) {
        this.parentRequest.sendTextPiece(str);
    }
}
