package com.microsoft.cognitiveservices.speech;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum PronunciationAssessmentGranularity {
    Phoneme(1),
    Word(2),
    FullText(3);

    private final int id;

    PronunciationAssessmentGranularity(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
