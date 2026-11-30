package com.tencent.liteav.base.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum LiteavLog$b {
    kAll(0),
    kInfo(1),
    kWarning(2),
    kError(3),
    kFatal(4),
    kNone(5);

    public int mNativeValue;

    LiteavLog$b(int i) {
        this.mNativeValue = i;
    }

    public static int a(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i != 3) {
            return i != 4 ? 6 : 5;
        }
        return 4;
    }
}
