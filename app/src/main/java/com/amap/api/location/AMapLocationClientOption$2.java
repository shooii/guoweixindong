package com.amap.api.location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class AMapLocationClientOption$2 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AMapLocationClientOption$AMapLocationPurpose.values().length];
        a = iArr;
        try {
            iArr[AMapLocationClientOption$AMapLocationPurpose.SignIn.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[AMapLocationClientOption$AMapLocationPurpose.Transport.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[AMapLocationClientOption$AMapLocationPurpose.Sport.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
