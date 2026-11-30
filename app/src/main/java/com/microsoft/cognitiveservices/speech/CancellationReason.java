package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum CancellationReason {
    Error(1),
    EndOfStream(2),
    CancelledByUser(3);

    private final int id;

    CancellationReason(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
