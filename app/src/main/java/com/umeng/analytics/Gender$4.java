package com.umeng.analytics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class Gender$4 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Gender.values().length];
        a = iArr;
        try {
            iArr[Gender.Male.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[Gender.Female.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[Gender.Unknown.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
