package com.microsoft.cognitiveservices.speech.audio;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum AudioStreamWaveFormat {
    PCM(1),
    ALAW(6),
    MULAW(7),
    G722(655);

    private final int id;

    AudioStreamWaveFormat(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
