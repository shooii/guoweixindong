package com.iflytek.sparkchain.core.tts;

import com.iflytek.sparkchain.core.Const;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum TTS$RequestType implements Const {
    Auto(0),
    OffLine(1),
    Online(2);

    private final int value;

    TTS$RequestType(int i) {
        this.value = i;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.value;
    }
}
