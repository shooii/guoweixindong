package com.amap.api.maps2d.model;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class NaviPara {

    @Deprecated
    public static final int DRIVING_AVOID_CONGESTION = 4;

    @Deprecated
    public static final int DRIVING_DEFAULT = 0;

    @Deprecated
    public static final int DRIVING_NO_HIGHWAY = 3;

    @Deprecated
    public static final int DRIVING_NO_HIGHWAY_AVOID_CONGESTION = 6;

    @Deprecated
    public static final int DRIVING_NO_HIGHWAY_AVOID_SHORT_MONEY = 5;

    @Deprecated
    public static final int DRIVING_NO_HIGHWAY_SAVE_MONEY_AVOID_CONGESTION = 8;

    @Deprecated
    public static final int DRIVING_SAVE_MONEY = 1;

    @Deprecated
    public static final int DRIVING_SAVE_MONEY_AVOID_CONGESTION = 7;

    @Deprecated
    public static final int DRIVING_SHORT_DISTANCE = 2;
    private int a = 0;
    private LatLng b;

    public int getNaviStyle() {
        return this.a;
    }

    public LatLng getTargetPoint() {
        return this.b;
    }

    public void setNaviStyle(int i) {
        if (i < 0 || i >= 9) {
            return;
        }
        this.a = i;
    }

    public void setTargetPoint(LatLng latLng) {
        this.b = latLng;
    }
}
