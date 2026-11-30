package com.tencent.liteav.videobase.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum d {
    UNKNOWN(0),
    BASELINE(1),
    MAIN(2),
    HIGH(3),
    BASELINE_RPS(11),
    MAIN_RPS(12),
    HIGH_RPS(13);

    private static final d[] h = values();
    public final int mValue;

    d(int i2) {
        this.mValue = i2;
    }

    public static d a(int i2) {
        for (d dVar : h) {
            if (dVar.mValue == i2) {
                return dVar;
            }
        }
        return UNKNOWN;
    }
}
