package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum PronunciationAssessmentGradingSystem {
    FivePoint(1),
    HundredMark(2);

    private final int id;

    PronunciationAssessmentGradingSystem(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
