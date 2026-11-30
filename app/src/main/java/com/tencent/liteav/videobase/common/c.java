package com.tencent.liteav.videobase.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum c {
    UNKNOWN(65535),
    IDR(0),
    P(1),
    B(6),
    P_MULTI_REF(7),
    I(8),
    SEI(17),
    SPS(18),
    PPS(19),
    VPS(20);

    private static final c[] k = values();
    public final int mValue;

    c(int i) {
        this.mValue = i;
    }

    public static c a(int i) {
        for (c cVar : k) {
            if (cVar.mValue == i) {
                return cVar;
            }
        }
        return UNKNOWN;
    }
}
