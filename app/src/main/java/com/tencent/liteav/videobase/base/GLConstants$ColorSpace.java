package com.tencent.liteav.videobase.base;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum GLConstants$ColorSpace {
    UNKNOWN(0),
    BT601(1),
    BT709(2);

    private final int mJniValue;

    GLConstants$ColorSpace(int i) {
        this.mJniValue = i;
    }

    public static GLConstants$ColorSpace a(int i) {
        for (GLConstants$ColorSpace gLConstants$ColorSpace : values()) {
            if (gLConstants$ColorSpace.mJniValue == i) {
                return gLConstants$ColorSpace;
            }
        }
        return UNKNOWN;
    }

    public final int getValue() {
        return this.mJniValue;
    }
}
