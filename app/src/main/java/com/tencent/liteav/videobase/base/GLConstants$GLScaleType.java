package com.tencent.liteav.videobase.base;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum GLConstants$GLScaleType {
    CENTER_CROP(0),
    FIT_CENTER(1),
    FILL(2);

    private static final GLConstants$GLScaleType[] d = values();
    public int mValue;

    GLConstants$GLScaleType(int i) {
        this.mValue = i;
    }

    public static GLConstants$GLScaleType a(int i) {
        for (GLConstants$GLScaleType gLConstants$GLScaleType : d) {
            if (gLConstants$GLScaleType.mValue == i) {
                return gLConstants$GLScaleType;
            }
        }
        return FIT_CENTER;
    }
}
