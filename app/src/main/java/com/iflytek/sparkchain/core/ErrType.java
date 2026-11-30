package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum ErrType implements Const {
    AUTH(0),
    HTTP(1),
    UNKNOWN(-1);

    private final int a;

    ErrType(int i) {
        this.a = i;
    }

    public static ErrType valueOf(int i) {
        if (i == 0) {
            return AUTH;
        }
        return i == 1 ? HTTP : UNKNOWN;
    }

    @Override // com.iflytek.sparkchain.core.Const
    public int getValue() {
        return this.a;
    }
}
