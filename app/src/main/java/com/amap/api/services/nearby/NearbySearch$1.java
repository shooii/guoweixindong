package com.amap.api.services.nearby;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class NearbySearch$1 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[NearbySearchFunctionType.values().length];
        a = iArr;
        try {
            iArr[NearbySearchFunctionType.DISTANCE_SEARCH.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[NearbySearchFunctionType.DRIVING_DISTANCE_SEARCH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
