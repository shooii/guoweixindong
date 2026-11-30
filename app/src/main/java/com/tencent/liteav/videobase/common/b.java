package com.tencent.liteav.videobase.common;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum b {
    UNKNOWN(-1),
    HDR10(0),
    HLG(1),
    UNSUPPORTED(2);

    final int mValue;

    b(int i) {
        this.mValue = i;
    }

    public static b a(int i) {
        if (i == 0) {
            return HDR10;
        }
        if (i != 1) {
            return i != 2 ? UNKNOWN : UNSUPPORTED;
        }
        return HLG;
    }
}
