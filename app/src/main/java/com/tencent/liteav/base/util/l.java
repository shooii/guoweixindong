package com.tencent.liteav.base.util;

import com.tencent.rtmp.TXLiveConstants;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum l {
    NORMAL(0),
    ROTATION_90(90),
    ROTATION_180(TXLiveConstants.RENDER_ROTATION_180),
    ROTATION_270(270);

    private static final l[] e = values();
    public final int mValue;

    l(int i) {
        this.mValue = i;
    }

    public static l a(int i) {
        for (l lVar : e) {
            if (lVar.mValue == i) {
                return lVar;
            }
        }
        return NORMAL;
    }

    public static boolean b(int i) {
        return i == 0 || i == 90 || i == 180 || i == 270;
    }

    public static int a(l lVar) {
        if (lVar != null) {
            return lVar.mValue;
        }
        return NORMAL.mValue;
    }
}
