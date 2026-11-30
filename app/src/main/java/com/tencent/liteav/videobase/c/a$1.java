package com.tencent.liteav.videobase.c;

import com.tencent.liteav.videobase.base.GLConstants$ColorRange;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class a$1 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[GLConstants$ColorRange.values().length];
        a = iArr;
        try {
            iArr[GLConstants$ColorRange.FULL_RANGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[GLConstants$ColorRange.UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[GLConstants$ColorRange.VIDEO_RANGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
