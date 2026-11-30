package com.microsoft.cognitiveservices.speech.transcription;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum ParticipantChangedReason {
    JoinedConversation(0),
    LeftConversation(1),
    Updated(2);

    private final int id;

    ParticipantChangedReason(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
