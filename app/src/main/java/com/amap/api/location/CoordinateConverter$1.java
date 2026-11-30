package com.amap.api.location;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public /* synthetic */ class CoordinateConverter$1 {
    static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[CoordinateConverter$CoordType.values().length];
        a = iArr;
        try {
            iArr[CoordinateConverter$CoordType.BAIDU.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[CoordinateConverter$CoordType.MAPBAR.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[CoordinateConverter$CoordType.MAPABC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            a[CoordinateConverter$CoordType.SOSOMAP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            a[CoordinateConverter$CoordType.ALIYUN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            a[CoordinateConverter$CoordType.GOOGLE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            a[CoordinateConverter$CoordType.GPS.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
