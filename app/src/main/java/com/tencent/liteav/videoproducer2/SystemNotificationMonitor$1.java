package com.tencent.liteav.videoproducer2;

import com.tencent.liteav.base.util.l;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class SystemNotificationMonitor$1 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[l.values().length];
        a = iArr;
        try {
            iArr[l.ROTATION_90.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[l.ROTATION_180.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[l.ROTATION_270.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[l.NORMAL.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
