package com.amap.api.services.poisearch;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiSearchV2$ShowFields {
    public static final int ALL = -1;
    public static final int BUSINESS = 2;
    public static final int CHILDREN = 1;
    public static final int DEFAULT = 0;
    public static final int INDOOR = 4;
    public static final int NAVI = 8;
    public static final int PHOTOS = 16;
    public int value;

    public PoiSearchV2$ShowFields() {
        this.value = 0;
    }

    public int getValue() {
        return this.value;
    }

    public void setValue(int i) {
        this.value = i;
    }

    public PoiSearchV2$ShowFields(int i) {
        this.value = i;
    }
}
