package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum NoMatchReason {
    NotRecognized(1),
    InitialSilenceTimeout(2),
    InitialBabbleTimeout(3),
    KeywordNotRecognized(4),
    EndSilenceTimeout(5);

    private final int id;

    NoMatchReason(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
