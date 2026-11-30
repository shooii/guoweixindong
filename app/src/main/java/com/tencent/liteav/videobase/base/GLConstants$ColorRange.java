package com.tencent.liteav.videobase.base;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum GLConstants$ColorRange {
    UNKNOWN(0),
    VIDEO_RANGE(1),
    FULL_RANGE(2);

    private final int mJniValue;

    GLConstants$ColorRange(int i) {
        this.mJniValue = i;
    }

    public static GLConstants$ColorRange a(int i) {
        for (GLConstants$ColorRange gLConstants$ColorRange : values()) {
            if (gLConstants$ColorRange.mJniValue == i) {
                return gLConstants$ColorRange;
            }
        }
        return UNKNOWN;
    }

    public final int getValue() {
        return this.mJniValue;
    }
}
