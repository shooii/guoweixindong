package com.tencent.liteav.videobase.base;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum GLConstants$a {
    BYTE_BUFFER(0),
    TEXTURE_2D(1),
    TEXTURE_OES(2),
    BYTE_ARRAY(3);

    private static final GLConstants$a[] e = values();
    public int mValue;

    GLConstants$a(int i) {
        this.mValue = i;
    }

    public static GLConstants$a a(int i) {
        for (GLConstants$a gLConstants$a : e) {
            if (gLConstants$a.mValue == i) {
                return gLConstants$a;
            }
        }
        return TEXTURE_2D;
    }
}
