package com.microsoft.cognitiveservices.speech.util;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum JsonValueJNI$ValueKind {
    ERROR(-1),
    END(0),
    OBJECT(123),
    ARRAY(91),
    STRING(34),
    NUMBER(49),
    BOOLEAN(98),
    NULL(110),
    UNSPECIFIED(63);

    private int id;

    JsonValueJNI$ValueKind(int i) {
        this.id = i;
    }

    public int getValue() {
        return this.id;
    }
}
