package com.tencent.liteav.videoproducer.producer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum a$a {
    OFF(0),
    AUTO(1),
    LOW(2),
    MEDIUM(3),
    HIGH(4);

    private final int mValue;

    a$a(int i) {
        this.mValue = i;
    }

    public static a$a a(int i) {
        for (a$a a_a : values()) {
            if (a_a.mValue == i) {
                return a_a;
            }
        }
        return OFF;
    }
}
